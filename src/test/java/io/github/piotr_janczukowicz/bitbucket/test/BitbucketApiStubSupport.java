package io.github.piotr_janczukowicz.bitbucket.test;

import static io.github.piotr_janczukowicz.http.HttpHeaderNames.CONTENT_TYPE;
import static io.github.piotr_janczukowicz.test.http.StubHttpServer.status;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketClient;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketClientConfiguration;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketClients;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketFlavor;
import io.github.piotr_janczukowicz.bitbucket.json.BitbucketJsonCodecs;
import io.github.piotr_janczukowicz.http.client.authentication.AuthenticationProviders;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import java.nio.charset.StandardCharsets;

public final class BitbucketApiStubSupport {

    private BitbucketApiStubSupport() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static String json(final Object value) {
        return new String(BitbucketJsonCodecs.cloud().encode(value), StandardCharsets.UTF_8);
    }

    public static BitbucketClient client(final StubHttpServer server) {
        final BitbucketClientConfiguration configuration = BitbucketClientConfiguration.builder()
                .settings(s -> s.baseUri(server.baseUri()))
                .flavor(BitbucketFlavor.CLOUD)
                .build();
        return BitbucketClients.create(AuthenticationProviders.bearer("token"), "bitbucket-test/1.0", configuration);
    }

    public static String baseUrl(final StubHttpServer server) {
        final String base = server.baseUri().toString();
        return base.endsWith("/") ? base.substring(0, base.length() - 1) : base;
    }

    public static StubHttpServer.StubResponse okJson(final String body) {
        return status(200).header(CONTENT_TYPE, "application/json").body(body.getBytes(StandardCharsets.UTF_8));
    }

    public static StubHttpServer.StubResponse noContent() {
        return status(204);
    }

    public static StubHttpServer.StubResponse notFound() {
        return status(404);
    }
}
