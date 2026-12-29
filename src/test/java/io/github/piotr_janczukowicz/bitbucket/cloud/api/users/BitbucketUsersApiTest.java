package io.github.piotr_janczukowicz.bitbucket.cloud.api.users;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketNotFoundException;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.CommonCatalogFixtures;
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
class BitbucketUsersApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private BitbucketUsersApi api() {
        return new BitbucketUsersApi(BitbucketApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new BitbucketUsersApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getCurrentUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketAccount.class, "account.json")));

        final BitbucketAccount result = api().getCurrentUser();
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.account());
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("GET /2.0/user");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getCurrentUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getCurrentUser());

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void getEmailAddressesForCurrentUser_shouldReturnTheText_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "echo hi"));

        final String text = api().getEmailAddressesForCurrentUser();
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(text).isEqualTo("echo hi");
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("GET /2.0/user/emails");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.headers().get("Accept")).contains("application/json, */*;q=0.1");
        });
    }

    @Test
    void getEmailAddressForCurrentUser_shouldReturnTheText_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "echo hi"));

        final String text = api().getEmailAddressForCurrentUser("email");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(text).isEqualTo("echo hi");
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("GET /2.0/user/emails/email");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.headers().get("Accept")).contains("application/json, */*;q=0.1");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getEmailAddressForCurrentUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketUsersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getEmailAddressForCurrentUser(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("email");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketAccount.class, "account.json")));

        final Optional<BitbucketAccount> result = api().getUser("selected_user");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.account());
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("GET /2.0/users/selected_user");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getUser_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketAccount> result = api().getUser("selected_user");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketUsersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getUser(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("selectedUser");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }
}
