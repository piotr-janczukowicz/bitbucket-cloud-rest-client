package io.github.piotr_janczukowicz.bitbucket.cloud.api.projects;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketNotFoundException;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketDefaultReviewerAndType;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedDefaultReviewerAndType;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketProject;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketUser;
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
class BitbucketProjectsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private BitbucketProjectsApi api() {
        return new BitbucketProjectsApi(BitbucketApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new BitbucketProjectsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void createProject_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketProject.class, "project.json")));

        final BitbucketProject result =
                api().createProject("workspace", ProjectsCatalogFixtures.createProjectPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.project());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/workspaces/workspace/projects");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createProject_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().createProject("workspace", ProjectsCatalogFixtures.createProjectPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void createProject_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketProjectsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createProject("workspace", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createProject_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketProjectsApi api = api();
        final BitbucketCreateProjectPayload payload = ProjectsCatalogFixtures.createProjectPayload();

        final Throwable thrown = catchThrowable(() -> api.createProject(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getProject_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketProject.class, "project.json")));

        final Optional<BitbucketProject> result = api().getProject("workspace", "project_key");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.project());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/projects/project_key");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getProject_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketProject> result = api().getProject("workspace", "project_key");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getProject_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketProjectsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getProject(value, "project_key"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateProject_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketProject.class, "project.json")));

        final BitbucketProject result =
                api().updateProject("workspace", "project_key", ProjectsCatalogFixtures.updateProjectPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.project());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/workspaces/workspace/projects/project_key");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateProject_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().updateProject("workspace", "project_key", ProjectsCatalogFixtures.updateProjectPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updateProject_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketProjectsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateProject("workspace", "project_key", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateProject_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketProjectsApi api = api();
        final BitbucketUpdateProjectPayload payload = ProjectsCatalogFixtures.updateProjectPayload();

        final Throwable thrown = catchThrowable(() -> api.updateProject(value, "project_key", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteProject_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteProject("workspace", "project_key");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("DELETE /2.0/workspaces/workspace/projects/project_key");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteProject_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteProject("workspace", "project_key"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteProject_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketProjectsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteProject(value, "project_key"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listProjectDefaultReviewers_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedDefaultReviewerAndType.class,
                                "paginated-default-reviewer-and-type.json")));

        final BitbucketPage<BitbucketDefaultReviewerAndType> page =
                api().listProjectDefaultReviewers("workspace", "project_key");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(CommonCatalogFixtures.paginatedDefaultReviewerAndType()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/projects/project_key/default-reviewers");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listProjectDefaultReviewers_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedDefaultReviewerAndType.class,
                                "paginated-default-reviewer-and-type.json")));

        final BitbucketPage<BitbucketDefaultReviewerAndType> page =
                api().listProjectDefaultReviewers("workspace", "project_key", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(CommonCatalogFixtures.paginatedDefaultReviewerAndType()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/projects/project_key/default-reviewers");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listProjectDefaultReviewers_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketProjectsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listProjectDefaultReviewers("workspace", "project_key", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listProjectDefaultReviewers_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketProjectsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listProjectDefaultReviewers(value, "project_key"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getProjectDefaultReviewer_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketUser.class, "user.json")));

        final Optional<BitbucketUser> result =
                api().getProjectDefaultReviewer("workspace", "project_key", "selected_user");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.user());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/projects/project_key/default-reviewers/selected_user");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getProjectDefaultReviewer_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketUser> result =
                api().getProjectDefaultReviewer("workspace", "project_key", "selected_user");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getProjectDefaultReviewer_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketProjectsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getProjectDefaultReviewer(value, "project_key", "selected_user"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addProjectDefaultReviewer_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketUser.class, "user.json")));

        final BitbucketUser result = api().addProjectDefaultReviewer("workspace", "project_key", "selected_user");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.user());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/workspaces/workspace/projects/project_key/default-reviewers/selected_user");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void addProjectDefaultReviewer_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().addProjectDefaultReviewer("workspace", "project_key", "selected_user"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addProjectDefaultReviewer_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketProjectsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.addProjectDefaultReviewer(value, "project_key", "selected_user"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteProjectDefaultReviewer_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteProjectDefaultReviewer("workspace", "project_key", "selected_user");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("DELETE /2.0/workspaces/workspace/projects/project_key/default-reviewers/selected_user");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteProjectDefaultReviewer_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteProjectDefaultReviewer("workspace", "project_key", "selected_user"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteProjectDefaultReviewer_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketProjectsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteProjectDefaultReviewer(value, "project_key", "selected_user"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listExplicitGroupPermissionsForProject_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedProjectGroupPermissions.class,
                                "paginated-project-group-permissions.json")));

        final BitbucketPage<BitbucketProjectGroupPermission> page =
                api().listExplicitGroupPermissionsForProject("workspace", "project_key");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(ProjectsCatalogFixtures.paginatedProjectGroupPermissions()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/projects/project_key/permissions-config/groups");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listExplicitGroupPermissionsForProject_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedProjectGroupPermissions.class,
                                "paginated-project-group-permissions.json")));

        final BitbucketPage<BitbucketProjectGroupPermission> page = api().listExplicitGroupPermissionsForProject(
                        "workspace", "project_key", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(ProjectsCatalogFixtures.paginatedProjectGroupPermissions()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/projects/project_key/permissions-config/groups");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listExplicitGroupPermissionsForProject_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketProjectsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listExplicitGroupPermissionsForProject("workspace", "project_key", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listExplicitGroupPermissionsForProject_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketProjectsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listExplicitGroupPermissionsForProject(value, "project_key"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getExplicitGroupPermissionForProject_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketProjectGroupPermission.class, "project-group-permission.json")));

        final Optional<BitbucketProjectGroupPermission> result =
                api().getExplicitGroupPermissionForProject("workspace", "project_key", "group_slug");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ProjectsCatalogFixtures.projectGroupPermission());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "GET /2.0/workspaces/workspace/projects/project_key/permissions-config/groups/group_slug");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getExplicitGroupPermissionForProject_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketProjectGroupPermission> result =
                api().getExplicitGroupPermissionForProject("workspace", "project_key", "group_slug");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getExplicitGroupPermissionForProject_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketProjectsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getExplicitGroupPermissionForProject(value, "project_key", "group_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateExplicitGroupPermissionForProject_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketProjectGroupPermission.class, "project-group-permission.json")));

        final BitbucketProjectGroupPermission result = api().updateExplicitGroupPermissionForProject(
                        "workspace",
                        "project_key",
                        "group_slug",
                        ProjectsCatalogFixtures.updateExplicitGroupPermissionForProjectPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectGroupPermission());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /2.0/workspaces/workspace/projects/project_key/permissions-config/groups/group_slug");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"permission\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateExplicitGroupPermissionForProject_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateExplicitGroupPermissionForProject(
                        "workspace",
                        "project_key",
                        "group_slug",
                        ProjectsCatalogFixtures.updateExplicitGroupPermissionForProjectPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updateExplicitGroupPermissionForProject_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketProjectsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.updateExplicitGroupPermissionForProject("workspace", "project_key", "group_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateExplicitGroupPermissionForProject_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketProjectsApi api = api();
        final BitbucketUpdateExplicitGroupPermissionForProjectPayload payload =
                ProjectsCatalogFixtures.updateExplicitGroupPermissionForProjectPayload();

        final Throwable thrown = catchThrowable(
                () -> api.updateExplicitGroupPermissionForProject(value, "project_key", "group_slug", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteExplicitGroupPermissionForProject_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteExplicitGroupPermissionForProject("workspace", "project_key", "group_slug");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /2.0/workspaces/workspace/projects/project_key/permissions-config/groups/group_slug");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteExplicitGroupPermissionForProject_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().deleteExplicitGroupPermissionForProject("workspace", "project_key", "group_slug"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteExplicitGroupPermissionForProject_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketProjectsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteExplicitGroupPermissionForProject(value, "project_key", "group_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listExplicitUserPermissionsForProject_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedProjectUserPermissions.class,
                                "paginated-project-user-permissions.json")));

        final BitbucketPage<BitbucketProjectUserPermission> page =
                api().listExplicitUserPermissionsForProject("workspace", "project_key");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(ProjectsCatalogFixtures.paginatedProjectUserPermissions()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/projects/project_key/permissions-config/users");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listExplicitUserPermissionsForProject_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedProjectUserPermissions.class,
                                "paginated-project-user-permissions.json")));

        final BitbucketPage<BitbucketProjectUserPermission> page =
                api().listExplicitUserPermissionsForProject("workspace", "project_key", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(ProjectsCatalogFixtures.paginatedProjectUserPermissions()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/workspaces/workspace/projects/project_key/permissions-config/users");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listExplicitUserPermissionsForProject_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketProjectsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listExplicitUserPermissionsForProject("workspace", "project_key", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listExplicitUserPermissionsForProject_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketProjectsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listExplicitUserPermissionsForProject(value, "project_key"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getExplicitUserPermissionForProject_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketProjectUserPermission.class, "project-user-permission.json")));

        final Optional<BitbucketProjectUserPermission> result =
                api().getExplicitUserPermissionForProject("workspace", "project_key", "selected_user_id");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ProjectsCatalogFixtures.projectUserPermission());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "GET /2.0/workspaces/workspace/projects/project_key/permissions-config/users/selected_user_id");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getExplicitUserPermissionForProject_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketProjectUserPermission> result =
                api().getExplicitUserPermissionForProject("workspace", "project_key", "selected_user_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getExplicitUserPermissionForProject_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketProjectsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getExplicitUserPermissionForProject(value, "project_key", "selected_user_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateExplicitUserPermissionForProject_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketProjectUserPermission.class, "project-user-permission.json")));

        final BitbucketProjectUserPermission result = api().updateExplicitUserPermissionForProject(
                        "workspace",
                        "project_key",
                        "selected_user_id",
                        ProjectsCatalogFixtures.updateExplicitUserPermissionForProjectPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ProjectsCatalogFixtures.projectUserPermission());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /2.0/workspaces/workspace/projects/project_key/permissions-config/users/selected_user_id");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"permission\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateExplicitUserPermissionForProject_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateExplicitUserPermissionForProject(
                        "workspace",
                        "project_key",
                        "selected_user_id",
                        ProjectsCatalogFixtures.updateExplicitUserPermissionForProjectPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updateExplicitUserPermissionForProject_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketProjectsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.updateExplicitUserPermissionForProject("workspace", "project_key", "selected_user_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateExplicitUserPermissionForProject_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketProjectsApi api = api();
        final BitbucketUpdateExplicitUserPermissionForProjectPayload payload =
                ProjectsCatalogFixtures.updateExplicitUserPermissionForProjectPayload();

        final Throwable thrown = catchThrowable(
                () -> api.updateExplicitUserPermissionForProject(value, "project_key", "selected_user_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteExplicitUserPermissionForProject_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteExplicitUserPermissionForProject("workspace", "project_key", "selected_user_id");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /2.0/workspaces/workspace/projects/project_key/permissions-config/users/selected_user_id");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteExplicitUserPermissionForProject_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().deleteExplicitUserPermissionForProject("workspace", "project_key", "selected_user_id"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteExplicitUserPermissionForProject_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketProjectsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.deleteExplicitUserPermissionForProject(value, "project_key", "selected_user_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }
}
