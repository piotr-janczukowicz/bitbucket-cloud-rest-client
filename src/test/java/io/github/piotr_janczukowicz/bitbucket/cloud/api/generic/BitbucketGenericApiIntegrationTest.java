package io.github.piotr_janczukowicz.bitbucket.cloud.api.generic;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.test.http.StubHttpServer.status;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketAuthenticationProviders;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketClient;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketClientConfiguration;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketClients;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketFlavor;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketListSpec;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketApiException;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketNotFoundException;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPage;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPageRequest;
import io.github.piotr_janczukowicz.http.HttpBody;
import io.github.piotr_janczukowicz.http.HttpHeaders;
import io.github.piotr_janczukowicz.http.HttpMethod;
import io.github.piotr_janczukowicz.http.client.HttpGenericApi;
import io.github.piotr_janczukowicz.http.client.authentication.AuthenticationProvider;
import io.github.piotr_janczukowicz.http.testsupport.AbstractGenericApiIntegrationTest;
import io.github.piotr_janczukowicz.http.testsupport.CredentialCase;
import io.github.piotr_janczukowicz.http.testsupport.WireOptions;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.test.http.StubHttpServer.RecordedRequest;
import io.github.piotr_janczukowicz.test.http.StubHttpServer.StubResponse;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

class BitbucketGenericApiIntegrationTest
        extends AbstractGenericApiIntegrationTest<BitbucketClient, BitbucketGenericRequest> {

    private static final String API_ROOT = "/2.0";
    private static final String ITEMS = "/items";
    private static final String USER_AGENT = "bitbucket-test/1.0";
    private static final BitbucketListSpec<String> STRINGS =
            BitbucketListSpec.cloud(JsonTypes.of(Wrapper.class), Wrapper::values, Wrapper::next, null);

    private record Wrapper(List<String> values, @Nullable String next) {}

    @Override
    protected BitbucketClient client(final URI server, final WireOptions options) {
        return client(server, options, BitbucketAuthenticationProviders.accessToken(options.token()));
    }

    private static BitbucketClient client(
            final URI server, final WireOptions options, final AuthenticationProvider authentication) {
        final BitbucketClientConfiguration configuration = BitbucketClientConfiguration.builder()
                .settings(options.settings(server))
                .flavor(BitbucketFlavor.CLOUD)
                .build();
        return BitbucketClients.create(authentication, USER_AGENT, configuration);
    }

    @Override
    protected HttpGenericApi<BitbucketGenericRequest> api(final BitbucketClient client) {
        return new BitbucketGenericApi(BitbucketCaller.of(client));
    }

    @Override
    protected BitbucketGenericRequest request(
            final HttpMethod method,
            final String path,
            final List<String> pathVariables,
            final Map<String, List<String>> query,
            final HttpHeaders headers,
            final @Nullable HttpBody body) {
        return new BitbucketGenericRequest(method, path, pathVariables, query, headers, body);
    }

    @Override
    protected String apiRoot() {
        return API_ROOT;
    }

    @Override
    protected List<CredentialCase<BitbucketClient>> credentialCases() {
        final String token = WireOptions.defaults().token();
        final String user = "dev@example.test";
        final String encoded =
                Base64.getEncoder().encodeToString((user + ":" + token).getBytes(StandardCharsets.UTF_8));
        return List.of(
                credential("bearer", BitbucketAuthenticationProviders.accessToken(token), "Bearer " + token),
                credential("basic", BitbucketAuthenticationProviders.apiToken(user, token), "Basic " + encoded));
    }

    private static CredentialCase<BitbucketClient> credential(
            final String name, final AuthenticationProvider authentication, final String authorization) {
        return new CredentialCase<>(
                name,
                server -> client(server, WireOptions.defaults(), authentication),
                Map.of("Authorization", authorization));
    }

    @Override
    protected StubResponse rateLimitedResponse() {
        return status(429).header("Retry-After", "0");
    }

    @Override
    protected Class<BitbucketNotFoundException> notFoundException() {
        return BitbucketNotFoundException.class;
    }

    @Override
    protected Class<BitbucketApiException> badRequestException() {
        return BitbucketApiException.class;
    }

    @Test
    void list_shouldFollowTheNextLink_whenTheFirstPageHasOne() throws Exception {
        final String next = HTTP.uri(API_ROOT + ITEMS + "?page=2").toString();
        stub(GET, ITEMS, json("{\"values\":[\"a\"],\"next\":\"" + next + "\"}"), json("{\"values\":[\"b\"]}"));
        final BitbucketClient client = client();

        final BitbucketPage<String> first = new BitbucketGenericApi(BitbucketCaller.of(client))
                .list(BitbucketGenericRequest.get(ITEMS), BitbucketPageRequest.byPage(2), STRINGS);
        final Optional<BitbucketPage<String>> second = first.next();

        assertSoftly(softly -> {
            softly.assertThat(first.items()).containsExactly("a");
            softly.assertThat(second).isPresent();
            softly.assertThat(second.orElseThrow().items()).containsExactly("b");
            softly.assertThat(HTTP.requests())
                    .extracting(RecordedRequest::path)
                    .containsExactly(API_ROOT + ITEMS, API_ROOT + ITEMS);
            softly.assertThat(HTTP.requests().getFirst().rawQuery()).isEqualTo("pagelen=2");
            softly.assertThat(HTTP.requests().getLast().rawQuery()).isEqualTo("page=2");
        });
    }

    @Test
    void list_shouldEndTheWalk_whenThePageHasNoNextLink() throws Exception {
        stub(GET, ITEMS, json("{\"values\":[\"a\"]}"));
        final BitbucketClient client = client();

        final List<String> all = new BitbucketGenericApi(BitbucketCaller.of(client))
                .list(BitbucketGenericRequest.get(ITEMS), BitbucketPageRequest.byPage(), STRINGS)
                .all();

        assertThat(all).containsExactly("a");
    }
}
