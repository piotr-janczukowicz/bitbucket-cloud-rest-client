package io.github.piotr_janczukowicz.bitbucket.cloud.api.addon;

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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class BitbucketAddonApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private BitbucketAddonApi api() {
        return new BitbucketAddonApi(BitbucketApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new BitbucketAddonApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void updateInstalledApp_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().updateInstalledApp(AddonCatalogFixtures.updateInstalledAppPayload());

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("PUT /2.0/addon");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"descriptor\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateInstalledApp_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().updateInstalledApp(AddonCatalogFixtures.updateInstalledAppPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updateInstalledApp_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketAddonApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateInstalledApp(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateInstalledAppWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().updateInstalledApp();

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("PUT /2.0/addon");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateInstalledAppWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateInstalledApp());

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void deleteInstalledApp_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteInstalledApp();

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("DELETE /2.0/addon");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteInstalledApp_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteInstalledApp());

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void getConnectAddonClientKey_shouldReturnTheText_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "echo hi"));

        final String text = api().getConnectAddonClientKey("addon_key");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(text).isEqualTo("echo hi");
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("GET /2.0/addon/addon_key/client-key");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.headers().get("Accept")).contains("text/plain, */*;q=0.1");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getConnectAddonClientKey_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketAddonApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getConnectAddonClientKey(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("addonKey");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }
}
