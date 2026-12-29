package io.github.piotr_janczukowicz.bitbucket.cloud.api.users;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketClient;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketNotFoundException;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.bitbucket.test.BitbucketApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class BitbucketUsersApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<BitbucketUsersApi, R> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            return request.apply(new BitbucketUsersApi(BitbucketCaller.of(client)));
        }
    }

    @Test
    void getCurrentUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/user",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketAccount.class, "account.json")));

        final BitbucketAccount result = call(BitbucketUsersApi::getCurrentUser);

        assertThat(result).isEqualTo(CommonCatalogFixtures.account());
        HTTP.verifyRequested(GET, "/2.0/user");
        HTTP.verifyAbsentBody(GET, "/2.0/user");
    }

    @Test
    void getCurrentUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/2.0/user", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketUsersApi, Object> request = BitbucketUsersApi::getCurrentUser;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(GET, "/2.0/user");
    }

    @Test
    void getEmailAddressesForCurrentUser_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(GET, "/2.0/user/emails", BitbucketApiStubSupport.okJson("echo hi"));

        final String text = call(BitbucketUsersApi::getEmailAddressesForCurrentUser);

        assertThat(text).isEqualTo("echo hi");
        HTTP.verifyRequested(GET, "/2.0/user/emails");
        HTTP.verifyAbsentBody(GET, "/2.0/user/emails");
        HTTP.verifyHeader(GET, "/2.0/user/emails", "Accept", "application/json, */*;q=0.1");
    }

    @Test
    void getEmailAddressForCurrentUser_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(GET, "/2.0/user/emails/email", BitbucketApiStubSupport.okJson("echo hi"));

        final String text = call(api -> api.getEmailAddressForCurrentUser("email"));

        assertThat(text).isEqualTo("echo hi");
        HTTP.verifyRequested(GET, "/2.0/user/emails/email");
        HTTP.verifyAbsentBody(GET, "/2.0/user/emails/email");
        HTTP.verifyHeader(GET, "/2.0/user/emails/email", "Accept", "application/json, */*;q=0.1");
    }

    @Test
    void getUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/users/selected_user",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketAccount.class, "account.json")));

        final Optional<BitbucketAccount> result = call(api -> api.getUser("selected_user"));

        assertThat(result).contains(CommonCatalogFixtures.account());
        HTTP.verifyRequested(GET, "/2.0/users/selected_user");
        HTTP.verifyAbsentBody(GET, "/2.0/users/selected_user");
    }

    @Test
    void getUser_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/2.0/users/selected_user", BitbucketApiStubSupport.notFound());

        final Optional<BitbucketAccount> result = call(api -> api.getUser("selected_user"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/users/selected_user");
    }
}
