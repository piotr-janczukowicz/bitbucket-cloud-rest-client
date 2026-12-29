package io.github.piotr_janczukowicz.bitbucket.cloud.api.properties;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketClient;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketNotFoundException;
import io.github.piotr_janczukowicz.bitbucket.test.BitbucketApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class BitbucketPropertiesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<BitbucketPropertiesApi, R> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            return request.apply(new BitbucketPropertiesApi(BitbucketCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<BitbucketPropertiesApi> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            request.accept(new BitbucketPropertiesApi(BitbucketCaller.of(client)));
        }
    }

    @Test
    void getCommitHostedPropertyValue_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/commit/commit/properties/app_key/property_name",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketApplicationProperty.class, "application-property.json")));

        final Optional<BitbucketApplicationProperty> result = call(api ->
                api.getCommitHostedPropertyValue("workspace", "repo_slug", "commit", "app_key", "property_name"));

        assertThat(result).contains(PropertiesCatalogFixtures.applicationProperty());
        HTTP.verifyRequested(
                GET, "/2.0/repositories/workspace/repo_slug/commit/commit/properties/app_key/property_name");
        HTTP.verifyAbsentBody(
                GET, "/2.0/repositories/workspace/repo_slug/commit/commit/properties/app_key/property_name");
    }

    @Test
    void getCommitHostedPropertyValue_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/commit/commit/properties/app_key/property_name",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketApplicationProperty> result = call(api ->
                api.getCommitHostedPropertyValue("workspace", "repo_slug", "commit", "app_key", "property_name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET, "/2.0/repositories/workspace/repo_slug/commit/commit/properties/app_key/property_name");
    }

    @Test
    void updateCommitHostedPropertyValue_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/commit/commit/properties/app_key/property_name",
                BitbucketApiStubSupport.noContent());

        run(api -> api.updateCommitHostedPropertyValue(
                "workspace",
                "repo_slug",
                "commit",
                "app_key",
                "property_name",
                PropertiesCatalogFixtures.updateCommitHostedPropertyValuePayload()));

        HTTP.verifyRequested(
                PUT, "/2.0/repositories/workspace/repo_slug/commit/commit/properties/app_key/property_name");
        HTTP.verifyBody(
                PUT,
                "/2.0/repositories/workspace/repo_slug/commit/commit/properties/app_key/property_name",
                BitbucketApiStubSupport.json(PropertiesCatalogFixtures.updateCommitHostedPropertyValuePayload()));
        HTTP.verifyHeader(
                PUT,
                "/2.0/repositories/workspace/repo_slug/commit/commit/properties/app_key/property_name",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateCommitHostedPropertyValue_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/commit/commit/properties/app_key/property_name",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketPropertiesApi> request = api -> api.updateCommitHostedPropertyValue(
                "workspace",
                "repo_slug",
                "commit",
                "app_key",
                "property_name",
                PropertiesCatalogFixtures.updateCommitHostedPropertyValuePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(
                PUT, "/2.0/repositories/workspace/repo_slug/commit/commit/properties/app_key/property_name");
    }

    @Test
    void deleteCommitHostedPropertyValue_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/commit/commit/properties/app_key/property_name",
                BitbucketApiStubSupport.noContent());

        run(api -> api.deleteCommitHostedPropertyValue("workspace", "repo_slug", "commit", "app_key", "property_name"));

        HTTP.verifyRequested(
                DELETE, "/2.0/repositories/workspace/repo_slug/commit/commit/properties/app_key/property_name");
        HTTP.verifyAbsentBody(
                DELETE, "/2.0/repositories/workspace/repo_slug/commit/commit/properties/app_key/property_name");
    }

    @Test
    void deleteCommitHostedPropertyValue_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/commit/commit/properties/app_key/property_name",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketPropertiesApi> request = api ->
                api.deleteCommitHostedPropertyValue("workspace", "repo_slug", "commit", "app_key", "property_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(
                DELETE, "/2.0/repositories/workspace/repo_slug/commit/commit/properties/app_key/property_name");
    }

    @Test
    void getRepositoryHostedPropertyValue_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/properties/app_key/property_name",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketApplicationProperty.class, "application-property.json")));

        final Optional<BitbucketApplicationProperty> result =
                call(api -> api.getRepositoryHostedPropertyValue("workspace", "repo_slug", "app_key", "property_name"));

        assertThat(result).contains(PropertiesCatalogFixtures.applicationProperty());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/properties/app_key/property_name");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/properties/app_key/property_name");
    }

    @Test
    void getRepositoryHostedPropertyValue_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/properties/app_key/property_name",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketApplicationProperty> result =
                call(api -> api.getRepositoryHostedPropertyValue("workspace", "repo_slug", "app_key", "property_name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/properties/app_key/property_name");
    }

    @Test
    void updateRepositoryHostedPropertyValue_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/properties/app_key/property_name",
                BitbucketApiStubSupport.noContent());

        run(api -> api.updateRepositoryHostedPropertyValue(
                "workspace",
                "repo_slug",
                "app_key",
                "property_name",
                PropertiesCatalogFixtures.updateRepositoryHostedPropertyValuePayload()));

        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/properties/app_key/property_name");
        HTTP.verifyBody(
                PUT,
                "/2.0/repositories/workspace/repo_slug/properties/app_key/property_name",
                BitbucketApiStubSupport.json(PropertiesCatalogFixtures.updateRepositoryHostedPropertyValuePayload()));
        HTTP.verifyHeader(
                PUT,
                "/2.0/repositories/workspace/repo_slug/properties/app_key/property_name",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateRepositoryHostedPropertyValue_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/properties/app_key/property_name",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketPropertiesApi> request = api -> api.updateRepositoryHostedPropertyValue(
                "workspace",
                "repo_slug",
                "app_key",
                "property_name",
                PropertiesCatalogFixtures.updateRepositoryHostedPropertyValuePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/properties/app_key/property_name");
    }

    @Test
    void deleteRepositoryHostedPropertyValue_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/properties/app_key/property_name",
                BitbucketApiStubSupport.noContent());

        run(api -> api.deleteRepositoryHostedPropertyValue("workspace", "repo_slug", "app_key", "property_name"));

        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/properties/app_key/property_name");
        HTTP.verifyAbsentBody(DELETE, "/2.0/repositories/workspace/repo_slug/properties/app_key/property_name");
    }

    @Test
    void deleteRepositoryHostedPropertyValue_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/properties/app_key/property_name",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketPropertiesApi> request =
                api -> api.deleteRepositoryHostedPropertyValue("workspace", "repo_slug", "app_key", "property_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/properties/app_key/property_name");
    }

    @Test
    void getPullRequestHostedPropertyValue_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pullrequests/pullrequest_id/properties/app_key/property_name",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketApplicationProperty.class, "application-property.json")));

        final Optional<BitbucketApplicationProperty> result = call(api -> api.getPullRequestHostedPropertyValue(
                "workspace", "repo_slug", "pullrequest_id", "app_key", "property_name"));

        assertThat(result).contains(PropertiesCatalogFixtures.applicationProperty());
        HTTP.verifyRequested(
                GET,
                "/2.0/repositories/workspace/repo_slug/pullrequests/pullrequest_id/properties/app_key/property_name");
        HTTP.verifyAbsentBody(
                GET,
                "/2.0/repositories/workspace/repo_slug/pullrequests/pullrequest_id/properties/app_key/property_name");
    }

    @Test
    void getPullRequestHostedPropertyValue_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/pullrequests/pullrequest_id/properties/app_key/property_name",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketApplicationProperty> result = call(api -> api.getPullRequestHostedPropertyValue(
                "workspace", "repo_slug", "pullrequest_id", "app_key", "property_name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET,
                "/2.0/repositories/workspace/repo_slug/pullrequests/pullrequest_id/properties/app_key/property_name");
    }

    @Test
    void updatePullRequestHostedPropertyValue_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pullrequests/pullrequest_id/properties/app_key/property_name",
                BitbucketApiStubSupport.noContent());

        run(api -> api.updatePullRequestHostedPropertyValue(
                "workspace",
                "repo_slug",
                "pullrequest_id",
                "app_key",
                "property_name",
                PropertiesCatalogFixtures.updatePullRequestHostedPropertyValuePayload()));

        HTTP.verifyRequested(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pullrequests/pullrequest_id/properties/app_key/property_name");
        HTTP.verifyBody(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pullrequests/pullrequest_id/properties/app_key/property_name",
                BitbucketApiStubSupport.json(PropertiesCatalogFixtures.updatePullRequestHostedPropertyValuePayload()));
        HTTP.verifyHeader(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pullrequests/pullrequest_id/properties/app_key/property_name",
                "Content-Type",
                "application/json");
    }

    @Test
    void updatePullRequestHostedPropertyValue_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pullrequests/pullrequest_id/properties/app_key/property_name",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketPropertiesApi> request = api -> api.updatePullRequestHostedPropertyValue(
                "workspace",
                "repo_slug",
                "pullrequest_id",
                "app_key",
                "property_name",
                PropertiesCatalogFixtures.updatePullRequestHostedPropertyValuePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/2.0/repositories/workspace/repo_slug/pullrequests/pullrequest_id/properties/app_key/property_name");
    }

    @Test
    void deletePullRequestHostedPropertyValue_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/pullrequests/pullrequest_id/properties/app_key/property_name",
                BitbucketApiStubSupport.noContent());

        run(api -> api.deletePullRequestHostedPropertyValue(
                "workspace", "repo_slug", "pullrequest_id", "app_key", "property_name"));

        HTTP.verifyRequested(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/pullrequests/pullrequest_id/properties/app_key/property_name");
        HTTP.verifyAbsentBody(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/pullrequests/pullrequest_id/properties/app_key/property_name");
    }

    @Test
    void deletePullRequestHostedPropertyValue_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/pullrequests/pullrequest_id/properties/app_key/property_name",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketPropertiesApi> request = api -> api.deletePullRequestHostedPropertyValue(
                "workspace", "repo_slug", "pullrequest_id", "app_key", "property_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/pullrequests/pullrequest_id/properties/app_key/property_name");
    }

    @Test
    void getUserHostedPropertyValue_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/users/selected_user/properties/app_key/property_name",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketApplicationProperty.class, "application-property.json")));

        final Optional<BitbucketApplicationProperty> result =
                call(api -> api.getUserHostedPropertyValue("selected_user", "app_key", "property_name"));

        assertThat(result).contains(PropertiesCatalogFixtures.applicationProperty());
        HTTP.verifyRequested(GET, "/2.0/users/selected_user/properties/app_key/property_name");
        HTTP.verifyAbsentBody(GET, "/2.0/users/selected_user/properties/app_key/property_name");
    }

    @Test
    void getUserHostedPropertyValue_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/2.0/users/selected_user/properties/app_key/property_name", BitbucketApiStubSupport.notFound());

        final Optional<BitbucketApplicationProperty> result =
                call(api -> api.getUserHostedPropertyValue("selected_user", "app_key", "property_name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/users/selected_user/properties/app_key/property_name");
    }

    @Test
    void updateUserHostedPropertyValue_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT, "/2.0/users/selected_user/properties/app_key/property_name", BitbucketApiStubSupport.noContent());

        run(api -> api.updateUserHostedPropertyValue(
                "selected_user",
                "app_key",
                "property_name",
                PropertiesCatalogFixtures.updateUserHostedPropertyValuePayload()));

        HTTP.verifyRequested(PUT, "/2.0/users/selected_user/properties/app_key/property_name");
        HTTP.verifyBody(
                PUT,
                "/2.0/users/selected_user/properties/app_key/property_name",
                BitbucketApiStubSupport.json(PropertiesCatalogFixtures.updateUserHostedPropertyValuePayload()));
        HTTP.verifyHeader(
                PUT, "/2.0/users/selected_user/properties/app_key/property_name", "Content-Type", "application/json");
    }

    @Test
    void updateUserHostedPropertyValue_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/2.0/users/selected_user/properties/app_key/property_name", BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketPropertiesApi> request = api -> api.updateUserHostedPropertyValue(
                "selected_user",
                "app_key",
                "property_name",
                PropertiesCatalogFixtures.updateUserHostedPropertyValuePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/users/selected_user/properties/app_key/property_name");
    }

    @Test
    void deleteUserHostedPropertyValue_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/2.0/users/selected_user/properties/app_key/property_name",
                BitbucketApiStubSupport.noContent());

        run(api -> api.deleteUserHostedPropertyValue("selected_user", "app_key", "property_name"));

        HTTP.verifyRequested(DELETE, "/2.0/users/selected_user/properties/app_key/property_name");
        HTTP.verifyAbsentBody(DELETE, "/2.0/users/selected_user/properties/app_key/property_name");
    }

    @Test
    void deleteUserHostedPropertyValue_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/2.0/users/selected_user/properties/app_key/property_name",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketPropertiesApi> request =
                api -> api.deleteUserHostedPropertyValue("selected_user", "app_key", "property_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/users/selected_user/properties/app_key/property_name");
    }
}
