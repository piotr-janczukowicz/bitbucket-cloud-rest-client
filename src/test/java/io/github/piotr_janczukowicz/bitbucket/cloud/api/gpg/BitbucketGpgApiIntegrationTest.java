package io.github.piotr_janczukowicz.bitbucket.cloud.api.gpg;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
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
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class BitbucketGpgApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<BitbucketGpgApi, R> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            return request.apply(new BitbucketGpgApi(BitbucketCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<BitbucketGpgApi> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            request.accept(new BitbucketGpgApi(BitbucketCaller.of(client)));
        }
    }

    @Test
    void listGpgKeys_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedGpgUserKeys page = BitbucketPaginatedGpgUserKeysBuilder.builder(
                        GpgCatalogFixtures.paginatedGpgUserKeys())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/users/selected_user/gpg-keys",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketGpgAccountKey> items =
                call(api -> api.listGpgKeys("selected_user").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/users/selected_user/gpg-keys");
        HTTP.verifyQueryParam(GET, "/2.0/users/selected_user/gpg-keys", "pagelen", "100");
        HTTP.verifyAbsentBody(GET, "/2.0/users/selected_user/gpg-keys");
    }

    @Test
    void listGpgKeys_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP) + "/2.0/users/selected_user/gpg-keys?page=2";
        final BitbucketPaginatedGpgUserKeys last = BitbucketPaginatedGpgUserKeysBuilder.builder(
                        GpgCatalogFixtures.paginatedGpgUserKeys())
                .next(null)
                .build();
        final BitbucketPaginatedGpgUserKeys first =
                BitbucketPaginatedGpgUserKeysBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/users/selected_user/gpg-keys",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketGpgAccountKey> items =
                call(api -> api.listGpgKeys("selected_user").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/users/selected_user/gpg-keys", 2);
        HTTP.verifyQueryParam(GET, "/2.0/users/selected_user/gpg-keys", "page", "2");
    }

    @Test
    void createGpgKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/users/selected_user/gpg-keys",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketGpgAccountKey.class, "gpg-account-key.json")));

        final BitbucketGpgAccountKey result =
                call(api -> api.createGpgKey("selected_user", GpgCatalogFixtures.createGpgKeyPayload()));

        assertThat(result).isEqualTo(GpgCatalogFixtures.gpgAccountKey());
        HTTP.verifyRequested(POST, "/2.0/users/selected_user/gpg-keys");
        HTTP.verifyBody(
                POST,
                "/2.0/users/selected_user/gpg-keys",
                BitbucketApiStubSupport.json(GpgCatalogFixtures.createGpgKeyPayload()));
        HTTP.verifyHeader(POST, "/2.0/users/selected_user/gpg-keys", "Content-Type", "application/json");
    }

    @Test
    void createGpgKey_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/2.0/users/selected_user/gpg-keys", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketGpgApi, Object> request =
                api -> api.createGpgKey("selected_user", GpgCatalogFixtures.createGpgKeyPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/users/selected_user/gpg-keys");
    }

    @Test
    void createGpgKeyWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/users/selected_user/gpg-keys",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketGpgAccountKey.class, "gpg-account-key.json")));

        final BitbucketGpgAccountKey result = call(api -> api.createGpgKey("selected_user"));

        assertThat(result).isEqualTo(GpgCatalogFixtures.gpgAccountKey());
        HTTP.verifyRequested(POST, "/2.0/users/selected_user/gpg-keys");
        HTTP.verifyAbsentBody(POST, "/2.0/users/selected_user/gpg-keys");
    }

    @Test
    void createGpgKeyWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/2.0/users/selected_user/gpg-keys", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketGpgApi, Object> request = api -> api.createGpgKey("selected_user");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/users/selected_user/gpg-keys");
    }

    @Test
    void getGpgKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/users/selected_user/gpg-keys/fingerprint",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketGpgAccountKey.class, "gpg-account-key.json")));

        final Optional<BitbucketGpgAccountKey> result = call(api -> api.getGpgKey("selected_user", "fingerprint"));

        assertThat(result).contains(GpgCatalogFixtures.gpgAccountKey());
        HTTP.verifyRequested(GET, "/2.0/users/selected_user/gpg-keys/fingerprint");
        HTTP.verifyAbsentBody(GET, "/2.0/users/selected_user/gpg-keys/fingerprint");
    }

    @Test
    void getGpgKey_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/2.0/users/selected_user/gpg-keys/fingerprint", BitbucketApiStubSupport.notFound());

        final Optional<BitbucketGpgAccountKey> result = call(api -> api.getGpgKey("selected_user", "fingerprint"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/users/selected_user/gpg-keys/fingerprint");
    }

    @Test
    void deleteGpgKey_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/2.0/users/selected_user/gpg-keys/fingerprint", BitbucketApiStubSupport.noContent());

        run(api -> api.deleteGpgKey("selected_user", "fingerprint"));

        HTTP.verifyRequested(DELETE, "/2.0/users/selected_user/gpg-keys/fingerprint");
        HTTP.verifyAbsentBody(DELETE, "/2.0/users/selected_user/gpg-keys/fingerprint");
    }

    @Test
    void deleteGpgKey_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/2.0/users/selected_user/gpg-keys/fingerprint", BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketGpgApi> request = api -> api.deleteGpgKey("selected_user", "fingerprint");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/users/selected_user/gpg-keys/fingerprint");
    }
}
