package io.github.piotr_janczukowicz.bitbucket.cloud.api.ssh;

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
class BitbucketSshApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private BitbucketSshApi api() {
        return new BitbucketSshApi(BitbucketApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new BitbucketSshApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listSshKeys_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketPaginatedSshUserKeys.class, "paginated-ssh-user-keys.json")));

        final BitbucketPage<BitbucketSshAccountKey> page = api().listSshKeys("selected_user");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SshCatalogFixtures.paginatedSshUserKeys().values());
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("GET /2.0/users/selected_user/ssh-keys");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listSshKeys_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(BitbucketPaginatedSshUserKeys.class, "paginated-ssh-user-keys.json")));

        final BitbucketPage<BitbucketSshAccountKey> page =
                api().listSshKeys("selected_user", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SshCatalogFixtures.paginatedSshUserKeys().values());
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("GET /2.0/users/selected_user/ssh-keys");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listSshKeys_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketSshApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listSshKeys("selected_user", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listSshKeys_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSshApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listSshKeys(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("selectedUser");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createSshKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketSshAccountKey.class, "ssh-account-key.json")));

        final BitbucketSshAccountKey result =
                api().createSshKey("selected_user", SshCatalogFixtures.createSshKeyPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(SshCatalogFixtures.sshAccountKey());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/users/selected_user/ssh-keys");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createSshKey_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().createSshKey("selected_user", SshCatalogFixtures.createSshKeyPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void createSshKey_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketSshApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createSshKey("selected_user", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createSshKey_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSshApi api = api();
        final BitbucketCreateSshKeyPayload payload = SshCatalogFixtures.createSshKeyPayload();

        final Throwable thrown = catchThrowable(() -> api.createSshKey(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("selectedUser");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createSshKeyWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketSshAccountKey.class, "ssh-account-key.json")));

        final BitbucketSshAccountKey result = api().createSshKey("selected_user");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(SshCatalogFixtures.sshAccountKey());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/users/selected_user/ssh-keys");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createSshKeyWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createSshKey("selected_user"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createSshKeyWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSshApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createSshKey(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("selectedUser");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getSshKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketSshAccountKey.class, "ssh-account-key.json")));

        final Optional<BitbucketSshAccountKey> result = api().getSshKey("selected_user", "key_id");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(SshCatalogFixtures.sshAccountKey());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/users/selected_user/ssh-keys/key_id");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getSshKey_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketSshAccountKey> result = api().getSshKey("selected_user", "key_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getSshKey_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSshApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getSshKey(value, "key_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("selectedUser");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateSshKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketSshAccountKey.class, "ssh-account-key.json")));

        final BitbucketSshAccountKey result =
                api().updateSshKey("selected_user", "key_id", SshCatalogFixtures.updateSshKeyPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(SshCatalogFixtures.sshAccountKey());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/users/selected_user/ssh-keys/key_id");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateSshKey_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().updateSshKey("selected_user", "key_id", SshCatalogFixtures.updateSshKeyPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updateSshKey_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketSshApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateSshKey("selected_user", "key_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateSshKey_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSshApi api = api();
        final BitbucketUpdateSshKeyPayload payload = SshCatalogFixtures.updateSshKeyPayload();

        final Throwable thrown = catchThrowable(() -> api.updateSshKey(value, "key_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("selectedUser");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateSshKeyWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketSshAccountKey.class, "ssh-account-key.json")));

        final BitbucketSshAccountKey result = api().updateSshKey("selected_user", "key_id");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(SshCatalogFixtures.sshAccountKey());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/users/selected_user/ssh-keys/key_id");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateSshKeyWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateSshKey("selected_user", "key_id"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateSshKeyWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSshApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateSshKey(value, "key_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("selectedUser");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteSshKey_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteSshKey("selected_user", "key_id");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("DELETE /2.0/users/selected_user/ssh-keys/key_id");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteSshKey_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteSshKey("selected_user", "key_id"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteSshKey_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSshApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteSshKey(value, "key_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("selectedUser");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }
}
