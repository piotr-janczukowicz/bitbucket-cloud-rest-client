package io.github.piotr_janczukowicz.bitbucket.cloud.api.addon;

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
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class BitbucketAddonApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<BitbucketAddonApi, R> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            return request.apply(new BitbucketAddonApi(BitbucketCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<BitbucketAddonApi> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            request.accept(new BitbucketAddonApi(BitbucketCaller.of(client)));
        }
    }

    @Test
    void updateInstalledApp_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/2.0/addon", BitbucketApiStubSupport.noContent());

        run(api -> api.updateInstalledApp(AddonCatalogFixtures.updateInstalledAppPayload()));

        HTTP.verifyRequested(PUT, "/2.0/addon");
        HTTP.verifyBody(
                PUT, "/2.0/addon", BitbucketApiStubSupport.json(AddonCatalogFixtures.updateInstalledAppPayload()));
        HTTP.verifyHeader(PUT, "/2.0/addon", "Content-Type", "application/json");
    }

    @Test
    void updateInstalledApp_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/2.0/addon", BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketAddonApi> request =
                api -> api.updateInstalledApp(AddonCatalogFixtures.updateInstalledAppPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/addon");
    }

    @Test
    void updateInstalledAppWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/2.0/addon", BitbucketApiStubSupport.noContent());

        run(BitbucketAddonApi::updateInstalledApp);

        HTTP.verifyRequested(PUT, "/2.0/addon");
        HTTP.verifyAbsentBody(PUT, "/2.0/addon");
    }

    @Test
    void updateInstalledAppWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/2.0/addon", BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketAddonApi> request = BitbucketAddonApi::updateInstalledApp;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/addon");
    }

    @Test
    void deleteInstalledApp_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/2.0/addon", BitbucketApiStubSupport.noContent());

        run(BitbucketAddonApi::deleteInstalledApp);

        HTTP.verifyRequested(DELETE, "/2.0/addon");
        HTTP.verifyAbsentBody(DELETE, "/2.0/addon");
    }

    @Test
    void deleteInstalledApp_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/2.0/addon", BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketAddonApi> request = BitbucketAddonApi::deleteInstalledApp;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/addon");
    }

    @Test
    void getConnectAddonClientKey_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(GET, "/2.0/addon/addon_key/client-key", BitbucketApiStubSupport.okJson("echo hi"));

        final String text = call(api -> api.getConnectAddonClientKey("addon_key"));

        assertThat(text).isEqualTo("echo hi");
        HTTP.verifyRequested(GET, "/2.0/addon/addon_key/client-key");
        HTTP.verifyAbsentBody(GET, "/2.0/addon/addon_key/client-key");
        HTTP.verifyHeader(GET, "/2.0/addon/addon_key/client-key", "Accept", "text/plain, */*;q=0.1");
    }
}
