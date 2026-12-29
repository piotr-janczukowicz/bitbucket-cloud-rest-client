package io.github.piotr_janczukowicz.bitbucket.cloud.api.gpg;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketNotFoundException;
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
class BitbucketGpgApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private BitbucketGpgApi api() {
        return new BitbucketGpgApi(BitbucketApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new BitbucketGpgApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listGpgKeys_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketPaginatedGpgUserKeys.class, "paginated-gpg-user-keys.json")));

        final BitbucketPage<BitbucketGpgAccountKey> page = api().listGpgKeys("selected_user");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            GpgCatalogFixtures.paginatedGpgUserKeys().values());
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("GET /2.0/users/selected_user/gpg-keys");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listGpgKeys_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketPaginatedGpgUserKeys.class, "paginated-gpg-user-keys.json")));

        final BitbucketPage<BitbucketGpgAccountKey> page =
                api().listGpgKeys("selected_user", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            GpgCatalogFixtures.paginatedGpgUserKeys().values());
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("GET /2.0/users/selected_user/gpg-keys");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listGpgKeys_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketGpgApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listGpgKeys("selected_user", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listGpgKeys_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketGpgApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listGpgKeys(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("selectedUser");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createGpgKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketGpgAccountKey.class, "gpg-account-key.json")));

        final BitbucketGpgAccountKey result =
                api().createGpgKey("selected_user", GpgCatalogFixtures.createGpgKeyPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(GpgCatalogFixtures.gpgAccountKey());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/users/selected_user/gpg-keys");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createGpgKey_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().createGpgKey("selected_user", GpgCatalogFixtures.createGpgKeyPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void createGpgKey_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketGpgApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createGpgKey("selected_user", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createGpgKey_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketGpgApi api = api();
        final BitbucketCreateGpgKeyPayload payload = GpgCatalogFixtures.createGpgKeyPayload();

        final Throwable thrown = catchThrowable(() -> api.createGpgKey(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("selectedUser");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createGpgKeyWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketGpgAccountKey.class, "gpg-account-key.json")));

        final BitbucketGpgAccountKey result = api().createGpgKey("selected_user");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(GpgCatalogFixtures.gpgAccountKey());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/users/selected_user/gpg-keys");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createGpgKeyWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createGpgKey("selected_user"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createGpgKeyWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketGpgApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createGpgKey(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("selectedUser");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getGpgKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketGpgAccountKey.class, "gpg-account-key.json")));

        final Optional<BitbucketGpgAccountKey> result = api().getGpgKey("selected_user", "fingerprint");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(GpgCatalogFixtures.gpgAccountKey());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/users/selected_user/gpg-keys/fingerprint");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getGpgKey_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketGpgAccountKey> result = api().getGpgKey("selected_user", "fingerprint");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getGpgKey_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketGpgApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getGpgKey(value, "fingerprint"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("selectedUser");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteGpgKey_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteGpgKey("selected_user", "fingerprint");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("DELETE /2.0/users/selected_user/gpg-keys/fingerprint");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteGpgKey_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteGpgKey("selected_user", "fingerprint"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteGpgKey_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketGpgApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteGpgKey(value, "fingerprint"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("selectedUser");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }
}
