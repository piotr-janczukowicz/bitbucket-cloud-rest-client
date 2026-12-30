package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketNotFoundException;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedPullRequests;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedRepositoryPermissions;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedWebhookSubscriptions;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketProject;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequest;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRepositoryPermission;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketWebhookSubscription;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketWorkspace;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPage;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPageRequest;
import io.github.piotr_janczukowicz.bitbucket.test.BitbucketApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class BitbucketWorkspacesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private BitbucketWorkspacesApi api() {
        return new BitbucketWorkspacesApi(BitbucketApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new BitbucketWorkspacesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listWorkspacesForCurrentUser_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedWorkspaceAccess.class, "paginated-workspace-access.json")));

        final BitbucketPage<BitbucketWorkspaceAccess> page = api().listWorkspacesForCurrentUser();
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            WorkspacesCatalogFixtures.paginatedWorkspaceAccess().values());
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("GET /2.0/user/workspaces");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listWorkspacesForCurrentUser_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedWorkspaceAccess.class, "paginated-workspace-access.json")));

        final BitbucketPage<BitbucketWorkspaceAccess> page =
                api().listWorkspacesForCurrentUser(WorkspacesCatalogFixtures.listWorkspacesForCurrentUserFilter());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            WorkspacesCatalogFixtures.paginatedWorkspaceAccess().values());
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("GET /2.0/user/workspaces");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
            softly.assertThat(request.uri()).hasParameter("q", "q");
        });
    }

    @Test
    void listWorkspacesForCurrentUser_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedWorkspaceAccess.class, "paginated-workspace-access.json")));

        final BitbucketPage<BitbucketWorkspaceAccess> page =
                api().listWorkspacesForCurrentUser(BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            WorkspacesCatalogFixtures.paginatedWorkspaceAccess().values());
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("GET /2.0/user/workspaces");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listWorkspacesForCurrentUser_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedWorkspaceAccess.class, "paginated-workspace-access.json")));

        final BitbucketPage<BitbucketWorkspaceAccess> page = api().listWorkspacesForCurrentUser(
                        WorkspacesCatalogFixtures.listWorkspacesForCurrentUserFilter(), BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            WorkspacesCatalogFixtures.paginatedWorkspaceAccess().values());
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("GET /2.0/user/workspaces");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
            softly.assertThat(request.uri()).hasParameter("q", "q");
        });
    }

    @Test
    void listWorkspacesForCurrentUser_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final BitbucketWorkspacesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listWorkspacesForCurrentUser((BitbucketListWorkspacesForCurrentUserFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkspacesForCurrentUser_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketWorkspacesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkspacesForCurrentUser((BitbucketPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getUserPermissionOnWorkspace_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketWorkspaceMembership.class, "workspace-membership.json")));

        final Optional<BitbucketWorkspaceMembership> result = api().getUserPermissionOnWorkspace("workspace");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(WorkspacesCatalogFixtures.workspaceMembership());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/user/workspaces/workspace/permission");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getUserPermissionOnWorkspace_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketWorkspaceMembership> result = api().getUserPermissionOnWorkspace("workspace");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getUserPermissionOnWorkspace_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketWorkspacesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getUserPermissionOnWorkspace(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getWorkspace_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketWorkspace.class, "workspace.json")));

        final Optional<BitbucketWorkspace> result = api().getWorkspace("workspace");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.workspace());
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("GET /2.0/workspaces/workspace");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getWorkspace_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketWorkspace> result = api().getWorkspace("workspace");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getWorkspace_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketWorkspacesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getWorkspace(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void searchCode_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketSearchCodeResponse.class, "search-code-response.json")));

        final BitbucketSearchCodeResponse result =
                api().searchCode("workspace", WorkspacesCatalogFixtures.searchCodePayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(WorkspacesCatalogFixtures.searchCodeResponse());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/workspaces/workspace/codesearch");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"query\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void searchCode_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().searchCode("workspace", WorkspacesCatalogFixtures.searchCodePayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void searchCode_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketWorkspacesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.searchCode("workspace", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void searchCode_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketWorkspacesApi api = api();
        final BitbucketSearchCodePayload payload = WorkspacesCatalogFixtures.searchCodePayload();

        final Throwable thrown = catchThrowable(() -> api.searchCode(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkspaceHooks_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedWebhookSubscriptions.class, "paginated-webhook-subscriptions.json")));

        final BitbucketPage<BitbucketWebhookSubscription> page = api().listWorkspaceHooks("workspace");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(CommonCatalogFixtures.paginatedWebhookSubscriptions()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("GET /2.0/workspaces/workspace/hooks");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listWorkspaceHooks_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedWebhookSubscriptions.class, "paginated-webhook-subscriptions.json")));

        final BitbucketPage<BitbucketWebhookSubscription> page =
                api().listWorkspaceHooks("workspace", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(CommonCatalogFixtures.paginatedWebhookSubscriptions()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("GET /2.0/workspaces/workspace/hooks");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listWorkspaceHooks_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketWorkspacesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkspaceHooks("workspace", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listWorkspaceHooks_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketWorkspacesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkspaceHooks(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createWorkspaceHook_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketWebhookSubscription.class, "webhook-subscription.json")));

        final BitbucketWebhookSubscription result =
                api().createWorkspaceHook("workspace", WorkspacesCatalogFixtures.createWorkspaceHookPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.webhookSubscription());
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("POST /2.0/workspaces/workspace/hooks");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createWorkspaceHook_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().createWorkspaceHook("workspace", WorkspacesCatalogFixtures.createWorkspaceHookPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void createWorkspaceHook_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketWorkspacesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createWorkspaceHook("workspace", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createWorkspaceHook_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketWorkspacesApi api = api();
        final BitbucketCreateWorkspaceHookPayload payload = WorkspacesCatalogFixtures.createWorkspaceHookPayload();

        final Throwable thrown = catchThrowable(() -> api.createWorkspaceHook(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getWorkspaceHook_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketWebhookSubscription.class, "webhook-subscription.json")));

        final Optional<BitbucketWebhookSubscription> result = api().getWorkspaceHook("workspace", "uid");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.webhookSubscription());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/hooks/uid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getWorkspaceHook_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketWebhookSubscription> result = api().getWorkspaceHook("workspace", "uid");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getWorkspaceHook_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketWorkspacesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getWorkspaceHook(value, "uid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateWorkspaceHook_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketWebhookSubscription.class, "webhook-subscription.json")));

        final BitbucketWebhookSubscription result =
                api().updateWorkspaceHook("workspace", "uid", WorkspacesCatalogFixtures.updateWorkspaceHookPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.webhookSubscription());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/workspaces/workspace/hooks/uid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateWorkspaceHook_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().updateWorkspaceHook("workspace", "uid", WorkspacesCatalogFixtures.updateWorkspaceHookPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updateWorkspaceHook_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketWorkspacesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateWorkspaceHook("workspace", "uid", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateWorkspaceHook_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketWorkspacesApi api = api();
        final BitbucketUpdateWorkspaceHookPayload payload = WorkspacesCatalogFixtures.updateWorkspaceHookPayload();

        final Throwable thrown = catchThrowable(() -> api.updateWorkspaceHook(value, "uid", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteWorkspaceHook_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteWorkspaceHook("workspace", "uid");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("DELETE /2.0/workspaces/workspace/hooks/uid");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteWorkspaceHook_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteWorkspaceHook("workspace", "uid"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteWorkspaceHook_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketWorkspacesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteWorkspaceHook(value, "uid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listUsersInWorkspace_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedWorkspaceMemberships.class, "paginated-workspace-memberships.json")));

        final BitbucketPage<BitbucketWorkspaceMembership> page = api().listUsersInWorkspace("workspace");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(WorkspacesCatalogFixtures.paginatedWorkspaceMemberships()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("GET /2.0/workspaces/workspace/members");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listUsersInWorkspace_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedWorkspaceMemberships.class, "paginated-workspace-memberships.json")));

        final BitbucketPage<BitbucketWorkspaceMembership> page =
                api().listUsersInWorkspace("workspace", WorkspacesCatalogFixtures.listUsersInWorkspaceFilter());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(WorkspacesCatalogFixtures.paginatedWorkspaceMemberships()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("GET /2.0/workspaces/workspace/members");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
            softly.assertThat(request.uri()).hasParameter("q", "q");
        });
    }

    @Test
    void listUsersInWorkspace_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedWorkspaceMemberships.class, "paginated-workspace-memberships.json")));

        final BitbucketPage<BitbucketWorkspaceMembership> page =
                api().listUsersInWorkspace("workspace", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(WorkspacesCatalogFixtures.paginatedWorkspaceMemberships()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("GET /2.0/workspaces/workspace/members");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listUsersInWorkspace_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedWorkspaceMemberships.class, "paginated-workspace-memberships.json")));

        final BitbucketPage<BitbucketWorkspaceMembership> page = api().listUsersInWorkspace(
                        "workspace",
                        WorkspacesCatalogFixtures.listUsersInWorkspaceFilter(),
                        BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(WorkspacesCatalogFixtures.paginatedWorkspaceMemberships()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("GET /2.0/workspaces/workspace/members");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
            softly.assertThat(request.uri()).hasParameter("q", "q");
        });
    }

    @Test
    void listUsersInWorkspace_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final BitbucketWorkspacesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listUsersInWorkspace("workspace", (BitbucketListUsersInWorkspaceFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listUsersInWorkspace_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketWorkspacesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listUsersInWorkspace("workspace", (BitbucketPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listUsersInWorkspace_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketWorkspacesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listUsersInWorkspace(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getUserMembershipForWorkspace_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketWorkspaceMembership.class, "workspace-membership.json")));

        final Optional<BitbucketWorkspaceMembership> result =
                api().getUserMembershipForWorkspace("workspace", "member");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(WorkspacesCatalogFixtures.workspaceMembership());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/members/member");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getUserMembershipForWorkspace_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketWorkspaceMembership> result =
                api().getUserMembershipForWorkspace("workspace", "member");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getUserMembershipForWorkspace_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketWorkspacesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getUserMembershipForWorkspace(value, "member"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listUserPermissionsInWorkspace_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedWorkspaceMemberships.class, "paginated-workspace-memberships.json")));

        final BitbucketPage<BitbucketWorkspaceMembership> page = api().listUserPermissionsInWorkspace("workspace");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(WorkspacesCatalogFixtures.paginatedWorkspaceMemberships()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/permissions");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listUserPermissionsInWorkspace_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedWorkspaceMemberships.class, "paginated-workspace-memberships.json")));

        final BitbucketPage<BitbucketWorkspaceMembership> page = api().listUserPermissionsInWorkspace(
                        "workspace", WorkspacesCatalogFixtures.listUserPermissionsInWorkspaceFilter());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(WorkspacesCatalogFixtures.paginatedWorkspaceMemberships()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/permissions");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
            softly.assertThat(request.uri()).hasParameter("q", "q");
        });
    }

    @Test
    void listUserPermissionsInWorkspace_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedWorkspaceMemberships.class, "paginated-workspace-memberships.json")));

        final BitbucketPage<BitbucketWorkspaceMembership> page =
                api().listUserPermissionsInWorkspace("workspace", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(WorkspacesCatalogFixtures.paginatedWorkspaceMemberships()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/permissions");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listUserPermissionsInWorkspace_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedWorkspaceMemberships.class, "paginated-workspace-memberships.json")));

        final BitbucketPage<BitbucketWorkspaceMembership> page = api().listUserPermissionsInWorkspace(
                        "workspace",
                        WorkspacesCatalogFixtures.listUserPermissionsInWorkspaceFilter(),
                        BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(WorkspacesCatalogFixtures.paginatedWorkspaceMemberships()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/permissions");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
            softly.assertThat(request.uri()).hasParameter("q", "q");
        });
    }

    @Test
    void listUserPermissionsInWorkspace_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final BitbucketWorkspacesApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.listUserPermissionsInWorkspace("workspace", (BitbucketListUserPermissionsInWorkspaceFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listUserPermissionsInWorkspace_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketWorkspacesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listUserPermissionsInWorkspace("workspace", (BitbucketPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listUserPermissionsInWorkspace_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketWorkspacesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listUserPermissionsInWorkspace(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAllRepositoryPermissionsForWorkspace_shouldReturnTheFirstPage_whenCalledWithTheDefaults()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedRepositoryPermissions.class,
                                "paginated-repository-permissions.json")));

        final BitbucketPage<BitbucketRepositoryPermission> page =
                api().listAllRepositoryPermissionsForWorkspace("workspace");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(CommonCatalogFixtures.paginatedRepositoryPermissions()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/permissions/repositories");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listAllRepositoryPermissionsForWorkspace_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedRepositoryPermissions.class,
                                "paginated-repository-permissions.json")));

        final BitbucketPage<BitbucketRepositoryPermission> page = api().listAllRepositoryPermissionsForWorkspace(
                        "workspace", WorkspacesCatalogFixtures.listAllRepositoryPermissionsForWorkspaceFilter());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(CommonCatalogFixtures.paginatedRepositoryPermissions()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/permissions/repositories");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
            softly.assertThat(request.uri()).hasParameter("q", "q");
        });
    }

    @Test
    void listAllRepositoryPermissionsForWorkspace_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedRepositoryPermissions.class,
                                "paginated-repository-permissions.json")));

        final BitbucketPage<BitbucketRepositoryPermission> page =
                api().listAllRepositoryPermissionsForWorkspace("workspace", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(CommonCatalogFixtures.paginatedRepositoryPermissions()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/permissions/repositories");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listAllRepositoryPermissionsForWorkspace_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedRepositoryPermissions.class,
                                "paginated-repository-permissions.json")));

        final BitbucketPage<BitbucketRepositoryPermission> page = api().listAllRepositoryPermissionsForWorkspace(
                        "workspace",
                        WorkspacesCatalogFixtures.listAllRepositoryPermissionsForWorkspaceFilter(),
                        BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(CommonCatalogFixtures.paginatedRepositoryPermissions()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/permissions/repositories");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
            softly.assertThat(request.uri()).hasParameter("q", "q");
        });
    }

    @Test
    void listAllRepositoryPermissionsForWorkspace_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final BitbucketWorkspacesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listAllRepositoryPermissionsForWorkspace(
                "workspace", (BitbucketListAllRepositoryPermissionsForWorkspaceFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAllRepositoryPermissionsForWorkspace_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketWorkspacesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listAllRepositoryPermissionsForWorkspace("workspace", (BitbucketPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listAllRepositoryPermissionsForWorkspace_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketWorkspacesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listAllRepositoryPermissionsForWorkspace(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepositoryPermissionsForWorkspace_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedRepositoryPermissions.class,
                                "paginated-repository-permissions.json")));

        final BitbucketPage<BitbucketRepositoryPermission> page =
                api().listRepositoryPermissionsForWorkspace("workspace", "repo_slug");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(CommonCatalogFixtures.paginatedRepositoryPermissions()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/permissions/repositories/repo_slug");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listRepositoryPermissionsForWorkspace_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedRepositoryPermissions.class,
                                "paginated-repository-permissions.json")));

        final BitbucketPage<BitbucketRepositoryPermission> page = api().listRepositoryPermissionsForWorkspace(
                        "workspace",
                        "repo_slug",
                        WorkspacesCatalogFixtures.listRepositoryPermissionsForWorkspaceFilter());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(CommonCatalogFixtures.paginatedRepositoryPermissions()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/permissions/repositories/repo_slug");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
            softly.assertThat(request.uri()).hasParameter("q", "q");
        });
    }

    @Test
    void listRepositoryPermissionsForWorkspace_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedRepositoryPermissions.class,
                                "paginated-repository-permissions.json")));

        final BitbucketPage<BitbucketRepositoryPermission> page =
                api().listRepositoryPermissionsForWorkspace("workspace", "repo_slug", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(CommonCatalogFixtures.paginatedRepositoryPermissions()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/permissions/repositories/repo_slug");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listRepositoryPermissionsForWorkspace_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedRepositoryPermissions.class,
                                "paginated-repository-permissions.json")));

        final BitbucketPage<BitbucketRepositoryPermission> page = api().listRepositoryPermissionsForWorkspace(
                        "workspace",
                        "repo_slug",
                        WorkspacesCatalogFixtures.listRepositoryPermissionsForWorkspaceFilter(),
                        BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(CommonCatalogFixtures.paginatedRepositoryPermissions()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/permissions/repositories/repo_slug");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
            softly.assertThat(request.uri()).hasParameter("q", "q");
        });
    }

    @Test
    void listRepositoryPermissionsForWorkspace_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final BitbucketWorkspacesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepositoryPermissionsForWorkspace(
                "workspace", "repo_slug", (BitbucketListRepositoryPermissionsForWorkspaceFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepositoryPermissionsForWorkspace_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketWorkspacesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listRepositoryPermissionsForWorkspace("workspace", "repo_slug", (BitbucketPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRepositoryPermissionsForWorkspace_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketWorkspacesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepositoryPermissionsForWorkspace(value, "repo_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listProjects_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedProjects.class, "paginated-projects.json")));

        final BitbucketPage<BitbucketProject> page = api().listProjects("workspace");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            WorkspacesCatalogFixtures.paginatedProjects().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/projects");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listProjects_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedProjects.class, "paginated-projects.json")));

        final BitbucketPage<BitbucketProject> page = api().listProjects("workspace", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            WorkspacesCatalogFixtures.paginatedProjects().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/projects");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listProjects_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketWorkspacesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listProjects("workspace", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listProjects_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketWorkspacesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listProjects(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkspacePullRequestsForUser_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketPaginatedPullRequests.class, "paginated-pull-requests.json")));

        final BitbucketPage<BitbucketPullRequest> page =
                api().listWorkspacePullRequestsForUser("workspace", "selected_user");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedPullRequests().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/pullrequests/selected_user");
            softly.assertThat(request.uri()).hasParameter("pagelen", "50");
        });
    }

    @Test
    void listWorkspacePullRequestsForUser_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketPaginatedPullRequests.class, "paginated-pull-requests.json")));

        final BitbucketPage<BitbucketPullRequest> page = api().listWorkspacePullRequestsForUser(
                        "workspace",
                        "selected_user",
                        WorkspacesCatalogFixtures.listWorkspacePullRequestsForUserFilter());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedPullRequests().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/pullrequests/selected_user");
            softly.assertThat(request.uri()).hasParameter("pagelen", "50");
            softly.assertThat(request.uri()).hasParameter("state", "OPEN");
        });
    }

    @Test
    void listWorkspacePullRequestsForUser_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketPaginatedPullRequests.class, "paginated-pull-requests.json")));

        final BitbucketPage<BitbucketPullRequest> page =
                api().listWorkspacePullRequestsForUser("workspace", "selected_user", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedPullRequests().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/pullrequests/selected_user");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listWorkspacePullRequestsForUser_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketPaginatedPullRequests.class, "paginated-pull-requests.json")));

        final BitbucketPage<BitbucketPullRequest> page = api().listWorkspacePullRequestsForUser(
                        "workspace",
                        "selected_user",
                        WorkspacesCatalogFixtures.listWorkspacePullRequestsForUserFilter(),
                        BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedPullRequests().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/pullrequests/selected_user");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
            softly.assertThat(request.uri()).hasParameter("state", "OPEN");
        });
    }

    @Test
    void listWorkspacePullRequestsForUser_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final BitbucketWorkspacesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkspacePullRequestsForUser(
                "workspace", "selected_user", (BitbucketListWorkspacePullRequestsForUserFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkspacePullRequestsForUser_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketWorkspacesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listWorkspacePullRequestsForUser("workspace", "selected_user", (BitbucketPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listWorkspacePullRequestsForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketWorkspacesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkspacePullRequestsForUser(value, "selected_user"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getWorkspaceSystemGpgPublicKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketGetWorkspaceSystemGpgPublicKeyResponse.class,
                                "get-workspace-system-gpg-public-key-response.json")));

        final Optional<BitbucketGetWorkspaceSystemGpgPublicKeyResponse> result =
                api().getWorkspaceSystemGpgPublicKey("workspace");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(WorkspacesCatalogFixtures.getWorkspaceSystemGpgPublicKeyResponse());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/settings/gpg/public-key");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getWorkspaceSystemGpgPublicKey_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketGetWorkspaceSystemGpgPublicKeyResponse> result =
                api().getWorkspaceSystemGpgPublicKey("workspace");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getWorkspaceSystemGpgPublicKey_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketWorkspacesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getWorkspaceSystemGpgPublicKey(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }
}
