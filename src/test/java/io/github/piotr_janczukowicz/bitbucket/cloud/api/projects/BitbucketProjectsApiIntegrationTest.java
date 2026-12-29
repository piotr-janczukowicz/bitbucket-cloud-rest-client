package io.github.piotr_janczukowicz.bitbucket.cloud.api.projects;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketClient;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketNotFoundException;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketDefaultReviewerAndType;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedDefaultReviewerAndType;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedDefaultReviewerAndTypeBuilder;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketProject;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketUser;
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
class BitbucketProjectsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<BitbucketProjectsApi, R> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            return request.apply(new BitbucketProjectsApi(BitbucketCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<BitbucketProjectsApi> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            request.accept(new BitbucketProjectsApi(BitbucketCaller.of(client)));
        }
    }

    @Test
    void createProject_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/workspaces/workspace/projects",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketProject.class, "project.json")));

        final BitbucketProject result =
                call(api -> api.createProject("workspace", ProjectsCatalogFixtures.createProjectPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.project());
        HTTP.verifyRequested(POST, "/2.0/workspaces/workspace/projects");
        HTTP.verifyBody(
                POST,
                "/2.0/workspaces/workspace/projects",
                BitbucketApiStubSupport.json(ProjectsCatalogFixtures.createProjectPayload()));
        HTTP.verifyHeader(POST, "/2.0/workspaces/workspace/projects", "Content-Type", "application/json");
    }

    @Test
    void createProject_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/2.0/workspaces/workspace/projects", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketProjectsApi, Object> request =
                api -> api.createProject("workspace", ProjectsCatalogFixtures.createProjectPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/workspaces/workspace/projects");
    }

    @Test
    void getProject_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/projects/project_key",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketProject.class, "project.json")));

        final Optional<BitbucketProject> result = call(api -> api.getProject("workspace", "project_key"));

        assertThat(result).contains(CommonCatalogFixtures.project());
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/projects/project_key");
        HTTP.verifyAbsentBody(GET, "/2.0/workspaces/workspace/projects/project_key");
    }

    @Test
    void getProject_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/2.0/workspaces/workspace/projects/project_key", BitbucketApiStubSupport.notFound());

        final Optional<BitbucketProject> result = call(api -> api.getProject("workspace", "project_key"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/projects/project_key");
    }

    @Test
    void updateProject_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/workspaces/workspace/projects/project_key",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketProject.class, "project.json")));

        final BitbucketProject result = call(
                api -> api.updateProject("workspace", "project_key", ProjectsCatalogFixtures.updateProjectPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.project());
        HTTP.verifyRequested(PUT, "/2.0/workspaces/workspace/projects/project_key");
        HTTP.verifyBody(
                PUT,
                "/2.0/workspaces/workspace/projects/project_key",
                BitbucketApiStubSupport.json(ProjectsCatalogFixtures.updateProjectPayload()));
        HTTP.verifyHeader(PUT, "/2.0/workspaces/workspace/projects/project_key", "Content-Type", "application/json");
    }

    @Test
    void updateProject_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/2.0/workspaces/workspace/projects/project_key", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketProjectsApi, Object> request =
                api -> api.updateProject("workspace", "project_key", ProjectsCatalogFixtures.updateProjectPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/workspaces/workspace/projects/project_key");
    }

    @Test
    void deleteProject_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/2.0/workspaces/workspace/projects/project_key", BitbucketApiStubSupport.noContent());

        run(api -> api.deleteProject("workspace", "project_key"));

        HTTP.verifyRequested(DELETE, "/2.0/workspaces/workspace/projects/project_key");
        HTTP.verifyAbsentBody(DELETE, "/2.0/workspaces/workspace/projects/project_key");
    }

    @Test
    void deleteProject_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/2.0/workspaces/workspace/projects/project_key", BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketProjectsApi> request = api -> api.deleteProject("workspace", "project_key");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/workspaces/workspace/projects/project_key");
    }

    @Test
    void listProjectDefaultReviewers_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedDefaultReviewerAndType page = BitbucketPaginatedDefaultReviewerAndTypeBuilder.builder(
                        CommonCatalogFixtures.paginatedDefaultReviewerAndType())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/projects/project_key/default-reviewers",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketDefaultReviewerAndType> items = call(api ->
                api.listProjectDefaultReviewers("workspace", "project_key").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/projects/project_key/default-reviewers");
        HTTP.verifyQueryParam(
                GET, "/2.0/workspaces/workspace/projects/project_key/default-reviewers", "pagelen", "100");
        HTTP.verifyAbsentBody(GET, "/2.0/workspaces/workspace/projects/project_key/default-reviewers");
    }

    @Test
    void listProjectDefaultReviewers_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP)
                + "/2.0/workspaces/workspace/projects/project_key/default-reviewers?page=2";
        final BitbucketPaginatedDefaultReviewerAndType last = BitbucketPaginatedDefaultReviewerAndTypeBuilder.builder(
                        CommonCatalogFixtures.paginatedDefaultReviewerAndType())
                .next(null)
                .build();
        final BitbucketPaginatedDefaultReviewerAndType first = BitbucketPaginatedDefaultReviewerAndTypeBuilder.builder(
                        last)
                .next(next)
                .build();
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/projects/project_key/default-reviewers",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketDefaultReviewerAndType> items = call(api ->
                api.listProjectDefaultReviewers("workspace", "project_key").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/projects/project_key/default-reviewers", 2);
        HTTP.verifyQueryParam(GET, "/2.0/workspaces/workspace/projects/project_key/default-reviewers", "page", "2");
    }

    @Test
    void getProjectDefaultReviewer_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/projects/project_key/default-reviewers/selected_user",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketUser.class, "user.json")));

        final Optional<BitbucketUser> result =
                call(api -> api.getProjectDefaultReviewer("workspace", "project_key", "selected_user"));

        assertThat(result).contains(CommonCatalogFixtures.user());
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/projects/project_key/default-reviewers/selected_user");
        HTTP.verifyAbsentBody(GET, "/2.0/workspaces/workspace/projects/project_key/default-reviewers/selected_user");
    }

    @Test
    void getProjectDefaultReviewer_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/projects/project_key/default-reviewers/selected_user",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketUser> result =
                call(api -> api.getProjectDefaultReviewer("workspace", "project_key", "selected_user"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/projects/project_key/default-reviewers/selected_user");
    }

    @Test
    void addProjectDefaultReviewer_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/workspaces/workspace/projects/project_key/default-reviewers/selected_user",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketUser.class, "user.json")));

        final BitbucketUser result =
                call(api -> api.addProjectDefaultReviewer("workspace", "project_key", "selected_user"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.user());
        HTTP.verifyRequested(PUT, "/2.0/workspaces/workspace/projects/project_key/default-reviewers/selected_user");
        HTTP.verifyAbsentBody(PUT, "/2.0/workspaces/workspace/projects/project_key/default-reviewers/selected_user");
    }

    @Test
    void addProjectDefaultReviewer_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/2.0/workspaces/workspace/projects/project_key/default-reviewers/selected_user",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketProjectsApi, Object> request =
                api -> api.addProjectDefaultReviewer("workspace", "project_key", "selected_user");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/workspaces/workspace/projects/project_key/default-reviewers/selected_user");
    }

    @Test
    void deleteProjectDefaultReviewer_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/2.0/workspaces/workspace/projects/project_key/default-reviewers/selected_user",
                BitbucketApiStubSupport.noContent());

        run(api -> api.deleteProjectDefaultReviewer("workspace", "project_key", "selected_user"));

        HTTP.verifyRequested(DELETE, "/2.0/workspaces/workspace/projects/project_key/default-reviewers/selected_user");
        HTTP.verifyAbsentBody(DELETE, "/2.0/workspaces/workspace/projects/project_key/default-reviewers/selected_user");
    }

    @Test
    void deleteProjectDefaultReviewer_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/2.0/workspaces/workspace/projects/project_key/default-reviewers/selected_user",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketProjectsApi> request =
                api -> api.deleteProjectDefaultReviewer("workspace", "project_key", "selected_user");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/workspaces/workspace/projects/project_key/default-reviewers/selected_user");
    }

    @Test
    void listExplicitGroupPermissionsForProject_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedProjectGroupPermissions page = BitbucketPaginatedProjectGroupPermissionsBuilder.builder(
                        ProjectsCatalogFixtures.paginatedProjectGroupPermissions())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/projects/project_key/permissions-config/groups",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketProjectGroupPermission> items =
                call(api -> api.listExplicitGroupPermissionsForProject("workspace", "project_key")
                        .all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/projects/project_key/permissions-config/groups");
        HTTP.verifyQueryParam(
                GET, "/2.0/workspaces/workspace/projects/project_key/permissions-config/groups", "pagelen", "100");
        HTTP.verifyAbsentBody(GET, "/2.0/workspaces/workspace/projects/project_key/permissions-config/groups");
    }

    @Test
    void listExplicitGroupPermissionsForProject_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP)
                + "/2.0/workspaces/workspace/projects/project_key/permissions-config/groups?page=2";
        final BitbucketPaginatedProjectGroupPermissions last = BitbucketPaginatedProjectGroupPermissionsBuilder.builder(
                        ProjectsCatalogFixtures.paginatedProjectGroupPermissions())
                .next(null)
                .build();
        final BitbucketPaginatedProjectGroupPermissions first =
                BitbucketPaginatedProjectGroupPermissionsBuilder.builder(last)
                        .next(next)
                        .build();
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/projects/project_key/permissions-config/groups",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketProjectGroupPermission> items =
                call(api -> api.listExplicitGroupPermissionsForProject("workspace", "project_key")
                        .all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/projects/project_key/permissions-config/groups", 2);
        HTTP.verifyQueryParam(
                GET, "/2.0/workspaces/workspace/projects/project_key/permissions-config/groups", "page", "2");
    }

    @Test
    void getExplicitGroupPermissionForProject_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/projects/project_key/permissions-config/groups/group_slug",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketProjectGroupPermission.class, "project-group-permission.json")));

        final Optional<BitbucketProjectGroupPermission> result =
                call(api -> api.getExplicitGroupPermissionForProject("workspace", "project_key", "group_slug"));

        assertThat(result).contains(ProjectsCatalogFixtures.projectGroupPermission());
        HTTP.verifyRequested(
                GET, "/2.0/workspaces/workspace/projects/project_key/permissions-config/groups/group_slug");
        HTTP.verifyAbsentBody(
                GET, "/2.0/workspaces/workspace/projects/project_key/permissions-config/groups/group_slug");
    }

    @Test
    void getExplicitGroupPermissionForProject_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/projects/project_key/permissions-config/groups/group_slug",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketProjectGroupPermission> result =
                call(api -> api.getExplicitGroupPermissionForProject("workspace", "project_key", "group_slug"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET, "/2.0/workspaces/workspace/projects/project_key/permissions-config/groups/group_slug");
    }

    @Test
    void updateExplicitGroupPermissionForProject_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/workspaces/workspace/projects/project_key/permissions-config/groups/group_slug",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketProjectGroupPermission.class, "project-group-permission.json")));

        final BitbucketProjectGroupPermission result = call(api -> api.updateExplicitGroupPermissionForProject(
                "workspace",
                "project_key",
                "group_slug",
                ProjectsCatalogFixtures.updateExplicitGroupPermissionForProjectPayload()));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectGroupPermission());
        HTTP.verifyRequested(
                PUT, "/2.0/workspaces/workspace/projects/project_key/permissions-config/groups/group_slug");
        HTTP.verifyBody(
                PUT,
                "/2.0/workspaces/workspace/projects/project_key/permissions-config/groups/group_slug",
                BitbucketApiStubSupport.json(ProjectsCatalogFixtures.updateExplicitGroupPermissionForProjectPayload()));
        HTTP.verifyHeader(
                PUT,
                "/2.0/workspaces/workspace/projects/project_key/permissions-config/groups/group_slug",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateExplicitGroupPermissionForProject_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/2.0/workspaces/workspace/projects/project_key/permissions-config/groups/group_slug",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketProjectsApi, Object> request = api -> api.updateExplicitGroupPermissionForProject(
                "workspace",
                "project_key",
                "group_slug",
                ProjectsCatalogFixtures.updateExplicitGroupPermissionForProjectPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(
                PUT, "/2.0/workspaces/workspace/projects/project_key/permissions-config/groups/group_slug");
    }

    @Test
    void deleteExplicitGroupPermissionForProject_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/2.0/workspaces/workspace/projects/project_key/permissions-config/groups/group_slug",
                BitbucketApiStubSupport.noContent());

        run(api -> api.deleteExplicitGroupPermissionForProject("workspace", "project_key", "group_slug"));

        HTTP.verifyRequested(
                DELETE, "/2.0/workspaces/workspace/projects/project_key/permissions-config/groups/group_slug");
        HTTP.verifyAbsentBody(
                DELETE, "/2.0/workspaces/workspace/projects/project_key/permissions-config/groups/group_slug");
    }

    @Test
    void deleteExplicitGroupPermissionForProject_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/2.0/workspaces/workspace/projects/project_key/permissions-config/groups/group_slug",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketProjectsApi> request =
                api -> api.deleteExplicitGroupPermissionForProject("workspace", "project_key", "group_slug");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(
                DELETE, "/2.0/workspaces/workspace/projects/project_key/permissions-config/groups/group_slug");
    }

    @Test
    void listExplicitUserPermissionsForProject_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedProjectUserPermissions page = BitbucketPaginatedProjectUserPermissionsBuilder.builder(
                        ProjectsCatalogFixtures.paginatedProjectUserPermissions())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/projects/project_key/permissions-config/users",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketProjectUserPermission> items =
                call(api -> api.listExplicitUserPermissionsForProject("workspace", "project_key")
                        .all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/projects/project_key/permissions-config/users");
        HTTP.verifyQueryParam(
                GET, "/2.0/workspaces/workspace/projects/project_key/permissions-config/users", "pagelen", "100");
        HTTP.verifyAbsentBody(GET, "/2.0/workspaces/workspace/projects/project_key/permissions-config/users");
    }

    @Test
    void listExplicitUserPermissionsForProject_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP)
                + "/2.0/workspaces/workspace/projects/project_key/permissions-config/users?page=2";
        final BitbucketPaginatedProjectUserPermissions last = BitbucketPaginatedProjectUserPermissionsBuilder.builder(
                        ProjectsCatalogFixtures.paginatedProjectUserPermissions())
                .next(null)
                .build();
        final BitbucketPaginatedProjectUserPermissions first = BitbucketPaginatedProjectUserPermissionsBuilder.builder(
                        last)
                .next(next)
                .build();
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/projects/project_key/permissions-config/users",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketProjectUserPermission> items =
                call(api -> api.listExplicitUserPermissionsForProject("workspace", "project_key")
                        .all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/workspaces/workspace/projects/project_key/permissions-config/users", 2);
        HTTP.verifyQueryParam(
                GET, "/2.0/workspaces/workspace/projects/project_key/permissions-config/users", "page", "2");
    }

    @Test
    void getExplicitUserPermissionForProject_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/projects/project_key/permissions-config/users/selected_user_id",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketProjectUserPermission.class, "project-user-permission.json")));

        final Optional<BitbucketProjectUserPermission> result =
                call(api -> api.getExplicitUserPermissionForProject("workspace", "project_key", "selected_user_id"));

        assertThat(result).contains(ProjectsCatalogFixtures.projectUserPermission());
        HTTP.verifyRequested(
                GET, "/2.0/workspaces/workspace/projects/project_key/permissions-config/users/selected_user_id");
        HTTP.verifyAbsentBody(
                GET, "/2.0/workspaces/workspace/projects/project_key/permissions-config/users/selected_user_id");
    }

    @Test
    void getExplicitUserPermissionForProject_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/workspaces/workspace/projects/project_key/permissions-config/users/selected_user_id",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketProjectUserPermission> result =
                call(api -> api.getExplicitUserPermissionForProject("workspace", "project_key", "selected_user_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET, "/2.0/workspaces/workspace/projects/project_key/permissions-config/users/selected_user_id");
    }

    @Test
    void updateExplicitUserPermissionForProject_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/workspaces/workspace/projects/project_key/permissions-config/users/selected_user_id",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketProjectUserPermission.class, "project-user-permission.json")));

        final BitbucketProjectUserPermission result = call(api -> api.updateExplicitUserPermissionForProject(
                "workspace",
                "project_key",
                "selected_user_id",
                ProjectsCatalogFixtures.updateExplicitUserPermissionForProjectPayload()));

        assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectUserPermission());
        HTTP.verifyRequested(
                PUT, "/2.0/workspaces/workspace/projects/project_key/permissions-config/users/selected_user_id");
        HTTP.verifyBody(
                PUT,
                "/2.0/workspaces/workspace/projects/project_key/permissions-config/users/selected_user_id",
                BitbucketApiStubSupport.json(ProjectsCatalogFixtures.updateExplicitUserPermissionForProjectPayload()));
        HTTP.verifyHeader(
                PUT,
                "/2.0/workspaces/workspace/projects/project_key/permissions-config/users/selected_user_id",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateExplicitUserPermissionForProject_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/2.0/workspaces/workspace/projects/project_key/permissions-config/users/selected_user_id",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketProjectsApi, Object> request = api -> api.updateExplicitUserPermissionForProject(
                "workspace",
                "project_key",
                "selected_user_id",
                ProjectsCatalogFixtures.updateExplicitUserPermissionForProjectPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(
                PUT, "/2.0/workspaces/workspace/projects/project_key/permissions-config/users/selected_user_id");
    }

    @Test
    void deleteExplicitUserPermissionForProject_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/2.0/workspaces/workspace/projects/project_key/permissions-config/users/selected_user_id",
                BitbucketApiStubSupport.noContent());

        run(api -> api.deleteExplicitUserPermissionForProject("workspace", "project_key", "selected_user_id"));

        HTTP.verifyRequested(
                DELETE, "/2.0/workspaces/workspace/projects/project_key/permissions-config/users/selected_user_id");
        HTTP.verifyAbsentBody(
                DELETE, "/2.0/workspaces/workspace/projects/project_key/permissions-config/users/selected_user_id");
    }

    @Test
    void deleteExplicitUserPermissionForProject_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/2.0/workspaces/workspace/projects/project_key/permissions-config/users/selected_user_id",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketProjectsApi> request =
                api -> api.deleteExplicitUserPermissionForProject("workspace", "project_key", "selected_user_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(
                DELETE, "/2.0/workspaces/workspace/projects/project_key/permissions-config/users/selected_user_id");
    }
}
