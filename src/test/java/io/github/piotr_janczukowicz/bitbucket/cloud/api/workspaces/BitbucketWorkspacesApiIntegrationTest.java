package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketClient;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketNotFoundException;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedPullRequests;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedPullRequestsBuilder;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedRepositoryPermissions;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedRepositoryPermissionsBuilder;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedWebhookSubscriptions;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedWebhookSubscriptionsBuilder;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketProject;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequest;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRepositoryPermission;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketWebhookSubscription;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketWorkspace;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.bitbucket.test.BitbucketApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class BitbucketWorkspacesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<BitbucketWorkspacesApi, R> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            return request.apply(new BitbucketWorkspacesApi(BitbucketCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<BitbucketWorkspacesApi> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            request.accept(new BitbucketWorkspacesApi(BitbucketCaller.of(client)));
        }
    }

    @Test
    void listWorkspacesForCurrentUser_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedWorkspaceAccess page = BitbucketPaginatedWorkspaceAccessBuilder.builder(
                        WorkspacesCatalogFixtures.paginatedWorkspaceAccess())
                .next(null)
                .build();
        HTTP.stub(GET, "/2.0/user/workspaces", BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketWorkspaceAccess> items =
                call(api -> api.listWorkspacesForCurrentUser().all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/user/workspaces");
        HTTP.verifyQueryParam(GET, "/2.0/user/workspaces", "pagelen", "100");
        HTTP.verifyNoQueryParam(GET, "/2.0/user/workspaces", "q");
        HTTP.verifyNoQueryParam(GET, "/2.0/user/workspaces", "sort");
        HTTP.verifyNoQueryParam(GET, "/2.0/user/workspaces", "administrator");
        HTTP.verifyAbsentBody(GET, "/2.0/user/workspaces");
    }

    @Test
    void listWorkspacesForCurrentUser_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP) + "/2.0/user/workspaces?page=2";
        final BitbucketPaginatedWorkspaceAccess last = BitbucketPaginatedWorkspaceAccessBuilder.builder(
                        WorkspacesCatalogFixtures.paginatedWorkspaceAccess())
                .next(null)
                .build();
        final BitbucketPaginatedWorkspaceAccess first = BitbucketPaginatedWorkspaceAccessBuilder.builder(last)
                .next(next)
                .build();
        HTTP.stub(
                GET,
                "/2.0/user/workspaces",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketWorkspaceAccess> items =
                call(api -> api.listWorkspacesForCurrentUser().all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/user/workspaces", 2);
        HTTP.verifyQueryParam(GET, "/2.0/user/workspaces", "page", "2");
    }

    @Test
    void getUserPermissionOnWorkspace_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/user/workspaces/workspace/permission",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketWorkspaceMembership.class, "workspace-membership.json")));

        final Optional<BitbucketWorkspaceMembership> result =
                call(api -> api.getUserPermissionOnWorkspace("workspace"));

        assertThat(result).contains(WorkspacesCatalogFixtures.workspaceMembership());
        HTTP.verifyRequested(GET, "/2.0/user/workspaces/workspace/permission");
        HTTP.verifyAbsentBody(GET, "/2.0/user/workspaces/workspace/permission");
    }

    @Test
    void getUserPermissionOnWorkspace_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/2.0/user/workspaces/workspace/permission", BitbucketApiStubSupport.notFound());

        final Optional<BitbucketWorkspaceMembership> result =
                call(api -> api.getUserPermissionOnWorkspace("workspace"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/user/workspaces/workspace/permission");
    }

    @Test
    void getWorkspace_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketWorkspace.class, "workspace.json")));

        final Optional<BitbucketWorkspace> result = call(api -> api.getWorkspace("workspace"));

        assertThat(result).contains(CommonCatalogFixtures.workspace());
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace");
        HTTP.verifyAbsentBody(GET, "/2.0/workspaces/workspace");
    }

    @Test
    void getWorkspace_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/2.0/workspaces/workspace", BitbucketApiStubSupport.notFound());

        final Optional<BitbucketWorkspace> result = call(api -> api.getWorkspace("workspace"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace");
    }

    @Test
    void searchCode_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/workspaces/workspace/codesearch",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketSearchCodeResponse.class, "search-code-response.json")));

        final BitbucketSearchCodeResponse result =
                call(api -> api.searchCode("workspace", WorkspacesCatalogFixtures.searchCodePayload()));

        assertThat(result).isEqualTo(WorkspacesCatalogFixtures.searchCodeResponse());
        HTTP.verifyRequested(POST, "/2.0/workspaces/workspace/codesearch");
        HTTP.verifyBody(
                POST,
                "/2.0/workspaces/workspace/codesearch",
                BitbucketApiStubSupport.json(WorkspacesCatalogFixtures.searchCodePayload()));
        HTTP.verifyHeader(POST, "/2.0/workspaces/workspace/codesearch", "Content-Type", "application/json");
    }

    @Test
    void searchCode_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/2.0/workspaces/workspace/codesearch", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketWorkspacesApi, Object> request =
                api -> api.searchCode("workspace", WorkspacesCatalogFixtures.searchCodePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/workspaces/workspace/codesearch");
    }

    @Test
    void listWorkspaceHooks_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedWebhookSubscriptions page = BitbucketPaginatedWebhookSubscriptionsBuilder.builder(
                        CommonCatalogFixtures.paginatedWebhookSubscriptions())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/hooks",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketWebhookSubscription> items =
                call(api -> api.listWorkspaceHooks("workspace").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/hooks");
        HTTP.verifyQueryParam(GET, "/2.0/workspaces/workspace/hooks", "pagelen", "100");
        HTTP.verifyAbsentBody(GET, "/2.0/workspaces/workspace/hooks");
    }

    @Test
    void listWorkspaceHooks_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP) + "/2.0/workspaces/workspace/hooks?page=2";
        final BitbucketPaginatedWebhookSubscriptions last = BitbucketPaginatedWebhookSubscriptionsBuilder.builder(
                        CommonCatalogFixtures.paginatedWebhookSubscriptions())
                .next(null)
                .build();
        final BitbucketPaginatedWebhookSubscriptions first = BitbucketPaginatedWebhookSubscriptionsBuilder.builder(last)
                .next(next)
                .build();
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/hooks",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketWebhookSubscription> items =
                call(api -> api.listWorkspaceHooks("workspace").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/hooks", 2);
        HTTP.verifyQueryParam(GET, "/2.0/workspaces/workspace/hooks", "page", "2");
    }

    @Test
    void createWorkspaceHook_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/workspaces/workspace/hooks",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketWebhookSubscription.class, "webhook-subscription.json")));

        final BitbucketWebhookSubscription result = call(
                api -> api.createWorkspaceHook("workspace", WorkspacesCatalogFixtures.createWorkspaceHookPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.webhookSubscription());
        HTTP.verifyRequested(POST, "/2.0/workspaces/workspace/hooks");
        HTTP.verifyBody(
                POST,
                "/2.0/workspaces/workspace/hooks",
                BitbucketApiStubSupport.json(WorkspacesCatalogFixtures.createWorkspaceHookPayload()));
        HTTP.verifyHeader(POST, "/2.0/workspaces/workspace/hooks", "Content-Type", "application/json");
    }

    @Test
    void createWorkspaceHook_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/2.0/workspaces/workspace/hooks", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketWorkspacesApi, Object> request =
                api -> api.createWorkspaceHook("workspace", WorkspacesCatalogFixtures.createWorkspaceHookPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/workspaces/workspace/hooks");
    }

    @Test
    void getWorkspaceHook_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/hooks/uid",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketWebhookSubscription.class, "webhook-subscription.json")));

        final Optional<BitbucketWebhookSubscription> result = call(api -> api.getWorkspaceHook("workspace", "uid"));

        assertThat(result).contains(CommonCatalogFixtures.webhookSubscription());
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/hooks/uid");
        HTTP.verifyAbsentBody(GET, "/2.0/workspaces/workspace/hooks/uid");
    }

    @Test
    void getWorkspaceHook_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/2.0/workspaces/workspace/hooks/uid", BitbucketApiStubSupport.notFound());

        final Optional<BitbucketWebhookSubscription> result = call(api -> api.getWorkspaceHook("workspace", "uid"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/hooks/uid");
    }

    @Test
    void updateWorkspaceHook_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/workspaces/workspace/hooks/uid",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketWebhookSubscription.class, "webhook-subscription.json")));

        final BitbucketWebhookSubscription result = call(api ->
                api.updateWorkspaceHook("workspace", "uid", WorkspacesCatalogFixtures.updateWorkspaceHookPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.webhookSubscription());
        HTTP.verifyRequested(PUT, "/2.0/workspaces/workspace/hooks/uid");
        HTTP.verifyBody(
                PUT,
                "/2.0/workspaces/workspace/hooks/uid",
                BitbucketApiStubSupport.json(WorkspacesCatalogFixtures.updateWorkspaceHookPayload()));
        HTTP.verifyHeader(PUT, "/2.0/workspaces/workspace/hooks/uid", "Content-Type", "application/json");
    }

    @Test
    void updateWorkspaceHook_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/2.0/workspaces/workspace/hooks/uid", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketWorkspacesApi, Object> request = api ->
                api.updateWorkspaceHook("workspace", "uid", WorkspacesCatalogFixtures.updateWorkspaceHookPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/workspaces/workspace/hooks/uid");
    }

    @Test
    void deleteWorkspaceHook_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/2.0/workspaces/workspace/hooks/uid", BitbucketApiStubSupport.noContent());

        run(api -> api.deleteWorkspaceHook("workspace", "uid"));

        HTTP.verifyRequested(DELETE, "/2.0/workspaces/workspace/hooks/uid");
        HTTP.verifyAbsentBody(DELETE, "/2.0/workspaces/workspace/hooks/uid");
    }

    @Test
    void deleteWorkspaceHook_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/2.0/workspaces/workspace/hooks/uid", BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketWorkspacesApi> request = api -> api.deleteWorkspaceHook("workspace", "uid");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/workspaces/workspace/hooks/uid");
    }

    @Test
    void listUsersInWorkspace_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedWorkspaceMemberships page = BitbucketPaginatedWorkspaceMembershipsBuilder.builder(
                        WorkspacesCatalogFixtures.paginatedWorkspaceMemberships())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/members",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketWorkspaceMembership> items =
                call(api -> api.listUsersInWorkspace("workspace").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/members");
        HTTP.verifyQueryParam(GET, "/2.0/workspaces/workspace/members", "pagelen", "100");
        HTTP.verifyNoQueryParam(GET, "/2.0/workspaces/workspace/members", "q");
        HTTP.verifyAbsentBody(GET, "/2.0/workspaces/workspace/members");
    }

    @Test
    void listUsersInWorkspace_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP) + "/2.0/workspaces/workspace/members?page=2";
        final BitbucketPaginatedWorkspaceMemberships last = BitbucketPaginatedWorkspaceMembershipsBuilder.builder(
                        WorkspacesCatalogFixtures.paginatedWorkspaceMemberships())
                .next(null)
                .build();
        final BitbucketPaginatedWorkspaceMemberships first = BitbucketPaginatedWorkspaceMembershipsBuilder.builder(last)
                .next(next)
                .build();
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/members",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketWorkspaceMembership> items =
                call(api -> api.listUsersInWorkspace("workspace").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/members", 2);
        HTTP.verifyQueryParam(GET, "/2.0/workspaces/workspace/members", "page", "2");
    }

    @Test
    void getUserMembershipForWorkspace_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/members/member",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketWorkspaceMembership.class, "workspace-membership.json")));

        final Optional<BitbucketWorkspaceMembership> result =
                call(api -> api.getUserMembershipForWorkspace("workspace", "member"));

        assertThat(result).contains(WorkspacesCatalogFixtures.workspaceMembership());
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/members/member");
        HTTP.verifyAbsentBody(GET, "/2.0/workspaces/workspace/members/member");
    }

    @Test
    void getUserMembershipForWorkspace_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/2.0/workspaces/workspace/members/member", BitbucketApiStubSupport.notFound());

        final Optional<BitbucketWorkspaceMembership> result =
                call(api -> api.getUserMembershipForWorkspace("workspace", "member"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/members/member");
    }

    @Test
    void listUserPermissionsInWorkspace_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedWorkspaceMemberships page = BitbucketPaginatedWorkspaceMembershipsBuilder.builder(
                        WorkspacesCatalogFixtures.paginatedWorkspaceMemberships())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/permissions",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketWorkspaceMembership> items =
                call(api -> api.listUserPermissionsInWorkspace("workspace").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/permissions");
        HTTP.verifyQueryParam(GET, "/2.0/workspaces/workspace/permissions", "pagelen", "100");
        HTTP.verifyNoQueryParam(GET, "/2.0/workspaces/workspace/permissions", "q");
        HTTP.verifyAbsentBody(GET, "/2.0/workspaces/workspace/permissions");
    }

    @Test
    void listUserPermissionsInWorkspace_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP) + "/2.0/workspaces/workspace/permissions?page=2";
        final BitbucketPaginatedWorkspaceMemberships last = BitbucketPaginatedWorkspaceMembershipsBuilder.builder(
                        WorkspacesCatalogFixtures.paginatedWorkspaceMemberships())
                .next(null)
                .build();
        final BitbucketPaginatedWorkspaceMemberships first = BitbucketPaginatedWorkspaceMembershipsBuilder.builder(last)
                .next(next)
                .build();
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/permissions",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketWorkspaceMembership> items =
                call(api -> api.listUserPermissionsInWorkspace("workspace").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/permissions", 2);
        HTTP.verifyQueryParam(GET, "/2.0/workspaces/workspace/permissions", "page", "2");
    }

    @Test
    void listAllRepositoryPermissionsForWorkspace_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedRepositoryPermissions page = BitbucketPaginatedRepositoryPermissionsBuilder.builder(
                        CommonCatalogFixtures.paginatedRepositoryPermissions())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/permissions/repositories",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketRepositoryPermission> items = call(
                api -> api.listAllRepositoryPermissionsForWorkspace("workspace").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/permissions/repositories");
        HTTP.verifyQueryParam(GET, "/2.0/workspaces/workspace/permissions/repositories", "pagelen", "100");
        HTTP.verifyNoQueryParam(GET, "/2.0/workspaces/workspace/permissions/repositories", "q");
        HTTP.verifyNoQueryParam(GET, "/2.0/workspaces/workspace/permissions/repositories", "sort");
        HTTP.verifyAbsentBody(GET, "/2.0/workspaces/workspace/permissions/repositories");
    }

    @Test
    void listAllRepositoryPermissionsForWorkspace_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next =
                BitbucketApiStubSupport.baseUrl(HTTP) + "/2.0/workspaces/workspace/permissions/repositories?page=2";
        final BitbucketPaginatedRepositoryPermissions last = BitbucketPaginatedRepositoryPermissionsBuilder.builder(
                        CommonCatalogFixtures.paginatedRepositoryPermissions())
                .next(null)
                .build();
        final BitbucketPaginatedRepositoryPermissions first = BitbucketPaginatedRepositoryPermissionsBuilder.builder(
                        last)
                .next(next)
                .build();
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/permissions/repositories",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketRepositoryPermission> items = call(
                api -> api.listAllRepositoryPermissionsForWorkspace("workspace").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/permissions/repositories", 2);
        HTTP.verifyQueryParam(GET, "/2.0/workspaces/workspace/permissions/repositories", "page", "2");
    }

    @Test
    void listRepositoryPermissionsForWorkspace_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedRepositoryPermissions page = BitbucketPaginatedRepositoryPermissionsBuilder.builder(
                        CommonCatalogFixtures.paginatedRepositoryPermissions())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/permissions/repositories/repo_slug",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketRepositoryPermission> items =
                call(api -> api.listRepositoryPermissionsForWorkspace("workspace", "repo_slug")
                        .all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/permissions/repositories/repo_slug");
        HTTP.verifyQueryParam(GET, "/2.0/workspaces/workspace/permissions/repositories/repo_slug", "pagelen", "100");
        HTTP.verifyNoQueryParam(GET, "/2.0/workspaces/workspace/permissions/repositories/repo_slug", "q");
        HTTP.verifyNoQueryParam(GET, "/2.0/workspaces/workspace/permissions/repositories/repo_slug", "sort");
        HTTP.verifyAbsentBody(GET, "/2.0/workspaces/workspace/permissions/repositories/repo_slug");
    }

    @Test
    void listRepositoryPermissionsForWorkspace_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP)
                + "/2.0/workspaces/workspace/permissions/repositories/repo_slug?page=2";
        final BitbucketPaginatedRepositoryPermissions last = BitbucketPaginatedRepositoryPermissionsBuilder.builder(
                        CommonCatalogFixtures.paginatedRepositoryPermissions())
                .next(null)
                .build();
        final BitbucketPaginatedRepositoryPermissions first = BitbucketPaginatedRepositoryPermissionsBuilder.builder(
                        last)
                .next(next)
                .build();
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/permissions/repositories/repo_slug",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketRepositoryPermission> items =
                call(api -> api.listRepositoryPermissionsForWorkspace("workspace", "repo_slug")
                        .all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/permissions/repositories/repo_slug", 2);
        HTTP.verifyQueryParam(GET, "/2.0/workspaces/workspace/permissions/repositories/repo_slug", "page", "2");
    }

    @Test
    void listProjects_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedProjects page = BitbucketPaginatedProjectsBuilder.builder(
                        WorkspacesCatalogFixtures.paginatedProjects())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/projects",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketProject> items =
                call(api -> api.listProjects("workspace").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/projects");
        HTTP.verifyQueryParam(GET, "/2.0/workspaces/workspace/projects", "pagelen", "100");
        HTTP.verifyAbsentBody(GET, "/2.0/workspaces/workspace/projects");
    }

    @Test
    void listProjects_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP) + "/2.0/workspaces/workspace/projects?page=2";
        final BitbucketPaginatedProjects last = BitbucketPaginatedProjectsBuilder.builder(
                        WorkspacesCatalogFixtures.paginatedProjects())
                .next(null)
                .build();
        final BitbucketPaginatedProjects first =
                BitbucketPaginatedProjectsBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/projects",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketProject> items =
                call(api -> api.listProjects("workspace").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/projects", 2);
        HTTP.verifyQueryParam(GET, "/2.0/workspaces/workspace/projects", "page", "2");
    }

    @Test
    void listWorkspacePullRequestsForUser_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedPullRequests page = BitbucketPaginatedPullRequestsBuilder.builder(
                        CommonCatalogFixtures.paginatedPullRequests())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/pullrequests/selected_user",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketPullRequest> items =
                call(api -> api.listWorkspacePullRequestsForUser("workspace", "selected_user")
                        .all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/pullrequests/selected_user");
        HTTP.verifyQueryParam(GET, "/2.0/workspaces/workspace/pullrequests/selected_user", "pagelen", "50");
        HTTP.verifyNoQueryParam(GET, "/2.0/workspaces/workspace/pullrequests/selected_user", "state");
        HTTP.verifyNoQueryParam(GET, "/2.0/workspaces/workspace/pullrequests/selected_user", "q");
        HTTP.verifyNoQueryParam(GET, "/2.0/workspaces/workspace/pullrequests/selected_user", "sort");
        HTTP.verifyAbsentBody(GET, "/2.0/workspaces/workspace/pullrequests/selected_user");
    }

    @Test
    void listWorkspacePullRequestsForUser_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next =
                BitbucketApiStubSupport.baseUrl(HTTP) + "/2.0/workspaces/workspace/pullrequests/selected_user?page=2";
        final BitbucketPaginatedPullRequests last = BitbucketPaginatedPullRequestsBuilder.builder(
                        CommonCatalogFixtures.paginatedPullRequests())
                .next(null)
                .build();
        final BitbucketPaginatedPullRequests first =
                BitbucketPaginatedPullRequestsBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/pullrequests/selected_user",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketPullRequest> items =
                call(api -> api.listWorkspacePullRequestsForUser("workspace", "selected_user")
                        .all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/pullrequests/selected_user", 2);
        HTTP.verifyQueryParam(GET, "/2.0/workspaces/workspace/pullrequests/selected_user", "page", "2");
    }

    @Test
    void getWorkspaceSystemGpgPublicKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/settings/gpg/public-key",
                BitbucketApiStubSupport.okJson(FileUtils.readString(
                        BitbucketGetWorkspaceSystemGpgPublicKeyResponse.class,
                        "get-workspace-system-gpg-public-key-response.json")));

        final Optional<BitbucketGetWorkspaceSystemGpgPublicKeyResponse> result =
                call(api -> api.getWorkspaceSystemGpgPublicKey("workspace"));

        assertThat(result).contains(WorkspacesCatalogFixtures.getWorkspaceSystemGpgPublicKeyResponse());
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/settings/gpg/public-key");
        HTTP.verifyAbsentBody(GET, "/2.0/workspaces/workspace/settings/gpg/public-key");
    }

    @Test
    void getWorkspaceSystemGpgPublicKey_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/2.0/workspaces/workspace/settings/gpg/public-key", BitbucketApiStubSupport.notFound());

        final Optional<BitbucketGetWorkspaceSystemGpgPublicKeyResponse> result =
                call(api -> api.getWorkspaceSystemGpgPublicKey("workspace"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/settings/gpg/public-key");
    }
}
