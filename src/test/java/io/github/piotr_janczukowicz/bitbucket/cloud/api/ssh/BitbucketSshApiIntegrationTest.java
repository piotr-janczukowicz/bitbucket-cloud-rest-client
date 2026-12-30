package io.github.piotr_janczukowicz.bitbucket.cloud.api.ssh;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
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
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class BitbucketSshApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<BitbucketSshApi, R> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            return request.apply(new BitbucketSshApi(BitbucketCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<BitbucketSshApi> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            request.accept(new BitbucketSshApi(BitbucketCaller.of(client)));
        }
    }

    @Test
    void listSshKeys_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedSshUserKeys page = BitbucketPaginatedSshUserKeysBuilder.builder(
                        SshCatalogFixtures.paginatedSshUserKeys())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/users/selected_user/ssh-keys",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketSshAccountKey> items =
                call(api -> api.listSshKeys("selected_user").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/users/selected_user/ssh-keys");
        HTTP.verifyQueryParam(GET, "/2.0/users/selected_user/ssh-keys", "pagelen", "100");
        HTTP.verifyAbsentBody(GET, "/2.0/users/selected_user/ssh-keys");
    }

    @Test
    void listSshKeys_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP) + "/2.0/users/selected_user/ssh-keys?page=2";
        final BitbucketPaginatedSshUserKeys last = BitbucketPaginatedSshUserKeysBuilder.builder(
                        SshCatalogFixtures.paginatedSshUserKeys())
                .next(null)
                .build();
        final BitbucketPaginatedSshUserKeys first =
                BitbucketPaginatedSshUserKeysBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/users/selected_user/ssh-keys",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketSshAccountKey> items =
                call(api -> api.listSshKeys("selected_user").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/users/selected_user/ssh-keys", 2);
        HTTP.verifyQueryParam(GET, "/2.0/users/selected_user/ssh-keys", "page", "2");
    }

    @Test
    void createSshKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/users/selected_user/ssh-keys",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketSshAccountKey.class, "ssh-account-key.json")));

        final BitbucketSshAccountKey result =
                call(api -> api.createSshKey("selected_user", SshCatalogFixtures.createSshKeyPayload()));

        assertThat(result).isEqualTo(SshCatalogFixtures.sshAccountKey());
        HTTP.verifyRequested(POST, "/2.0/users/selected_user/ssh-keys");
        HTTP.verifyBody(
                POST,
                "/2.0/users/selected_user/ssh-keys",
                BitbucketApiStubSupport.json(SshCatalogFixtures.createSshKeyPayload()));
        HTTP.verifyHeader(POST, "/2.0/users/selected_user/ssh-keys", "Content-Type", "application/json");
    }

    @Test
    void createSshKey_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/2.0/users/selected_user/ssh-keys", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketSshApi, Object> request =
                api -> api.createSshKey("selected_user", SshCatalogFixtures.createSshKeyPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/users/selected_user/ssh-keys");
    }

    @Test
    void createSshKeyWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/users/selected_user/ssh-keys",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketSshAccountKey.class, "ssh-account-key.json")));

        final BitbucketSshAccountKey result = call(api -> api.createSshKey("selected_user"));

        assertThat(result).isEqualTo(SshCatalogFixtures.sshAccountKey());
        HTTP.verifyRequested(POST, "/2.0/users/selected_user/ssh-keys");
        HTTP.verifyAbsentBody(POST, "/2.0/users/selected_user/ssh-keys");
    }

    @Test
    void createSshKeyWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/2.0/users/selected_user/ssh-keys", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketSshApi, Object> request = api -> api.createSshKey("selected_user");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/users/selected_user/ssh-keys");
    }

    @Test
    void getSshKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/users/selected_user/ssh-keys/key_id",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketSshAccountKey.class, "ssh-account-key.json")));

        final Optional<BitbucketSshAccountKey> result = call(api -> api.getSshKey("selected_user", "key_id"));

        assertThat(result).contains(SshCatalogFixtures.sshAccountKey());
        HTTP.verifyRequested(GET, "/2.0/users/selected_user/ssh-keys/key_id");
        HTTP.verifyAbsentBody(GET, "/2.0/users/selected_user/ssh-keys/key_id");
    }

    @Test
    void getSshKey_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/2.0/users/selected_user/ssh-keys/key_id", BitbucketApiStubSupport.notFound());

        final Optional<BitbucketSshAccountKey> result = call(api -> api.getSshKey("selected_user", "key_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/users/selected_user/ssh-keys/key_id");
    }

    @Test
    void updateSshKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/users/selected_user/ssh-keys/key_id",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketSshAccountKey.class, "ssh-account-key.json")));

        final BitbucketSshAccountKey result =
                call(api -> api.updateSshKey("selected_user", "key_id", SshCatalogFixtures.updateSshKeyPayload()));

        assertThat(result).isEqualTo(SshCatalogFixtures.sshAccountKey());
        HTTP.verifyRequested(PUT, "/2.0/users/selected_user/ssh-keys/key_id");
        HTTP.verifyBody(
                PUT,
                "/2.0/users/selected_user/ssh-keys/key_id",
                BitbucketApiStubSupport.json(SshCatalogFixtures.updateSshKeyPayload()));
        HTTP.verifyHeader(PUT, "/2.0/users/selected_user/ssh-keys/key_id", "Content-Type", "application/json");
    }

    @Test
    void updateSshKey_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/2.0/users/selected_user/ssh-keys/key_id", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketSshApi, Object> request =
                api -> api.updateSshKey("selected_user", "key_id", SshCatalogFixtures.updateSshKeyPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/users/selected_user/ssh-keys/key_id");
    }

    @Test
    void updateSshKeyWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/users/selected_user/ssh-keys/key_id",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketSshAccountKey.class, "ssh-account-key.json")));

        final BitbucketSshAccountKey result = call(api -> api.updateSshKey("selected_user", "key_id"));

        assertThat(result).isEqualTo(SshCatalogFixtures.sshAccountKey());
        HTTP.verifyRequested(PUT, "/2.0/users/selected_user/ssh-keys/key_id");
        HTTP.verifyAbsentBody(PUT, "/2.0/users/selected_user/ssh-keys/key_id");
    }

    @Test
    void updateSshKeyWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/2.0/users/selected_user/ssh-keys/key_id", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketSshApi, Object> request = api -> api.updateSshKey("selected_user", "key_id");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/users/selected_user/ssh-keys/key_id");
    }

    @Test
    void deleteSshKey_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/2.0/users/selected_user/ssh-keys/key_id", BitbucketApiStubSupport.noContent());

        run(api -> api.deleteSshKey("selected_user", "key_id"));

        HTTP.verifyRequested(DELETE, "/2.0/users/selected_user/ssh-keys/key_id");
        HTTP.verifyAbsentBody(DELETE, "/2.0/users/selected_user/ssh-keys/key_id");
    }

    @Test
    void deleteSshKey_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/2.0/users/selected_user/ssh-keys/key_id", BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketSshApi> request = api -> api.deleteSshKey("selected_user", "key_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/users/selected_user/ssh-keys/key_id");
    }
}
