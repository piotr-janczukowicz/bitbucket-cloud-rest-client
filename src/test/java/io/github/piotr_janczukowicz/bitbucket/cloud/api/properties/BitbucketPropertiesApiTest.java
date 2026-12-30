package io.github.piotr_janczukowicz.bitbucket.cloud.api.properties;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketNotFoundException;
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
class BitbucketPropertiesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private BitbucketPropertiesApi api() {
        return new BitbucketPropertiesApi(BitbucketApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new BitbucketPropertiesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getCommitHostedPropertyValue_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketApplicationProperty.class, "application-property.json")));

        final Optional<BitbucketApplicationProperty> result =
                api().getCommitHostedPropertyValue("workspace", "repo_slug", "commit", "app_key", "property_name");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(PropertiesCatalogFixtures.applicationProperty());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "GET /2.0/repositories/workspace/repo_slug/commit/commit/properties/app_key/property_name");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getCommitHostedPropertyValue_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketApplicationProperty> result =
                api().getCommitHostedPropertyValue("workspace", "repo_slug", "commit", "app_key", "property_name");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getCommitHostedPropertyValue_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPropertiesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.getCommitHostedPropertyValue(value, "repo_slug", "commit", "app_key", "property_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateCommitHostedPropertyValue_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().updateCommitHostedPropertyValue(
                        "workspace",
                        "repo_slug",
                        "commit",
                        "app_key",
                        "property_name",
                        PropertiesCatalogFixtures.updateCommitHostedPropertyValuePayload());

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /2.0/repositories/workspace/repo_slug/commit/commit/properties/app_key/property_name");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"_attributes\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateCommitHostedPropertyValue_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateCommitHostedPropertyValue(
                        "workspace",
                        "repo_slug",
                        "commit",
                        "app_key",
                        "property_name",
                        PropertiesCatalogFixtures.updateCommitHostedPropertyValuePayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updateCommitHostedPropertyValue_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketPropertiesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateCommitHostedPropertyValue(
                "workspace", "repo_slug", "commit", "app_key", "property_name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateCommitHostedPropertyValue_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPropertiesApi api = api();
        final BitbucketUpdateCommitHostedPropertyValuePayload payload =
                PropertiesCatalogFixtures.updateCommitHostedPropertyValuePayload();

        final Throwable thrown = catchThrowable(() ->
                api.updateCommitHostedPropertyValue(value, "repo_slug", "commit", "app_key", "property_name", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteCommitHostedPropertyValue_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteCommitHostedPropertyValue("workspace", "repo_slug", "commit", "app_key", "property_name");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /2.0/repositories/workspace/repo_slug/commit/commit/properties/app_key/property_name");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteCommitHostedPropertyValue_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().deleteCommitHostedPropertyValue("workspace", "repo_slug", "commit", "app_key", "property_name"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteCommitHostedPropertyValue_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPropertiesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.deleteCommitHostedPropertyValue(value, "repo_slug", "commit", "app_key", "property_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRepositoryHostedPropertyValue_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketApplicationProperty.class, "application-property.json")));

        final Optional<BitbucketApplicationProperty> result =
                api().getRepositoryHostedPropertyValue("workspace", "repo_slug", "app_key", "property_name");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(PropertiesCatalogFixtures.applicationProperty());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/properties/app_key/property_name");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRepositoryHostedPropertyValue_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketApplicationProperty> result =
                api().getRepositoryHostedPropertyValue("workspace", "repo_slug", "app_key", "property_name");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRepositoryHostedPropertyValue_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPropertiesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.getRepositoryHostedPropertyValue(value, "repo_slug", "app_key", "property_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateRepositoryHostedPropertyValue_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().updateRepositoryHostedPropertyValue(
                        "workspace",
                        "repo_slug",
                        "app_key",
                        "property_name",
                        PropertiesCatalogFixtures.updateRepositoryHostedPropertyValuePayload());

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/repositories/workspace/repo_slug/properties/app_key/property_name");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"_attributes\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateRepositoryHostedPropertyValue_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateRepositoryHostedPropertyValue(
                        "workspace",
                        "repo_slug",
                        "app_key",
                        "property_name",
                        PropertiesCatalogFixtures.updateRepositoryHostedPropertyValuePayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updateRepositoryHostedPropertyValue_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketPropertiesApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.updateRepositoryHostedPropertyValue("workspace", "repo_slug", "app_key", "property_name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateRepositoryHostedPropertyValue_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketPropertiesApi api = api();
        final BitbucketUpdateRepositoryHostedPropertyValuePayload payload =
                PropertiesCatalogFixtures.updateRepositoryHostedPropertyValuePayload();

        final Throwable thrown = catchThrowable(
                () -> api.updateRepositoryHostedPropertyValue(value, "repo_slug", "app_key", "property_name", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteRepositoryHostedPropertyValue_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteRepositoryHostedPropertyValue("workspace", "repo_slug", "app_key", "property_name");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("DELETE /2.0/repositories/workspace/repo_slug/properties/app_key/property_name");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteRepositoryHostedPropertyValue_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().deleteRepositoryHostedPropertyValue("workspace", "repo_slug", "app_key", "property_name"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteRepositoryHostedPropertyValue_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketPropertiesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.deleteRepositoryHostedPropertyValue(value, "repo_slug", "app_key", "property_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPullRequestHostedPropertyValue_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketApplicationProperty.class, "application-property.json")));

        final Optional<BitbucketApplicationProperty> result = api().getPullRequestHostedPropertyValue(
                        "workspace", "repo_slug", "pullrequest_id", "app_key", "property_name");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(PropertiesCatalogFixtures.applicationProperty());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "GET /2.0/repositories/workspace/repo_slug/pullrequests/pullrequest_id/properties/app_key/property_name");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getPullRequestHostedPropertyValue_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketApplicationProperty> result = api().getPullRequestHostedPropertyValue(
                        "workspace", "repo_slug", "pullrequest_id", "app_key", "property_name");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPullRequestHostedPropertyValue_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPropertiesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getPullRequestHostedPropertyValue(
                value, "repo_slug", "pullrequest_id", "app_key", "property_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updatePullRequestHostedPropertyValue_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().updatePullRequestHostedPropertyValue(
                        "workspace",
                        "repo_slug",
                        "pullrequest_id",
                        "app_key",
                        "property_name",
                        PropertiesCatalogFixtures.updatePullRequestHostedPropertyValuePayload());

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /2.0/repositories/workspace/repo_slug/pullrequests/pullrequest_id/properties/app_key/property_name");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"_attributes\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updatePullRequestHostedPropertyValue_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updatePullRequestHostedPropertyValue(
                        "workspace",
                        "repo_slug",
                        "pullrequest_id",
                        "app_key",
                        "property_name",
                        PropertiesCatalogFixtures.updatePullRequestHostedPropertyValuePayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updatePullRequestHostedPropertyValue_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketPropertiesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updatePullRequestHostedPropertyValue(
                "workspace", "repo_slug", "pullrequest_id", "app_key", "property_name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updatePullRequestHostedPropertyValue_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketPropertiesApi api = api();
        final BitbucketUpdatePullRequestHostedPropertyValuePayload payload =
                PropertiesCatalogFixtures.updatePullRequestHostedPropertyValuePayload();

        final Throwable thrown = catchThrowable(() -> api.updatePullRequestHostedPropertyValue(
                value, "repo_slug", "pullrequest_id", "app_key", "property_name", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deletePullRequestHostedPropertyValue_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deletePullRequestHostedPropertyValue(
                        "workspace", "repo_slug", "pullrequest_id", "app_key", "property_name");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /2.0/repositories/workspace/repo_slug/pullrequests/pullrequest_id/properties/app_key/property_name");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deletePullRequestHostedPropertyValue_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deletePullRequestHostedPropertyValue(
                        "workspace", "repo_slug", "pullrequest_id", "app_key", "property_name"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deletePullRequestHostedPropertyValue_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketPropertiesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deletePullRequestHostedPropertyValue(
                value, "repo_slug", "pullrequest_id", "app_key", "property_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getUserHostedPropertyValue_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketApplicationProperty.class, "application-property.json")));

        final Optional<BitbucketApplicationProperty> result =
                api().getUserHostedPropertyValue("selected_user", "app_key", "property_name");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(PropertiesCatalogFixtures.applicationProperty());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/users/selected_user/properties/app_key/property_name");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getUserHostedPropertyValue_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketApplicationProperty> result =
                api().getUserHostedPropertyValue("selected_user", "app_key", "property_name");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getUserHostedPropertyValue_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPropertiesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getUserHostedPropertyValue(value, "app_key", "property_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("selectedUser");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateUserHostedPropertyValue_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().updateUserHostedPropertyValue(
                        "selected_user",
                        "app_key",
                        "property_name",
                        PropertiesCatalogFixtures.updateUserHostedPropertyValuePayload());

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/users/selected_user/properties/app_key/property_name");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"_attributes\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateUserHostedPropertyValue_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateUserHostedPropertyValue(
                        "selected_user",
                        "app_key",
                        "property_name",
                        PropertiesCatalogFixtures.updateUserHostedPropertyValuePayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updateUserHostedPropertyValue_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketPropertiesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.updateUserHostedPropertyValue("selected_user", "app_key", "property_name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateUserHostedPropertyValue_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPropertiesApi api = api();
        final BitbucketUpdateUserHostedPropertyValuePayload payload =
                PropertiesCatalogFixtures.updateUserHostedPropertyValuePayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateUserHostedPropertyValue(value, "app_key", "property_name", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("selectedUser");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteUserHostedPropertyValue_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteUserHostedPropertyValue("selected_user", "app_key", "property_name");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("DELETE /2.0/users/selected_user/properties/app_key/property_name");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteUserHostedPropertyValue_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteUserHostedPropertyValue("selected_user", "app_key", "property_name"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteUserHostedPropertyValue_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketPropertiesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteUserHostedPropertyValue(value, "app_key", "property_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("selectedUser");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }
}
