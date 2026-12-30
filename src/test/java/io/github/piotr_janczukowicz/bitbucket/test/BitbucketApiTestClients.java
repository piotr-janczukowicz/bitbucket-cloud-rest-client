package io.github.piotr_janczukowicz.bitbucket.test;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketClient;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketClientConfiguration;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketFlavor;
import io.github.piotr_janczukowicz.bitbucket.client.internal.ClientStacks;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.client.authentication.AuthenticationProviders;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import java.io.IOException;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import org.mockito.ArgumentCaptor;

public final class BitbucketApiTestClients {

    public static final URI BASE = URI.create("https://api.bitbucket.org/2.0/");

    private BitbucketApiTestClients() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static BitbucketCaller caller(final HttpTransport transport) {
        return BitbucketCaller.of(client(transport, BASE, BitbucketFlavor.CLOUD));
    }

    public static BitbucketClient client(
            final HttpTransport transport, final URI baseUri, final BitbucketFlavor flavor) {
        final BitbucketClientConfiguration configuration = BitbucketClientConfiguration.builder()
                .settings(s -> s.baseUri(baseUri))
                .flavor(flavor)
                .build();
        return ClientStacks.assemble(
                        transport,
                        AuthenticationProviders.bearer("token"),
                        "bitbucket-test/1.0",
                        configuration,
                        (stack, retry, detector) -> stack)
                .build();
    }

    public static HttpRequest singleRequest(final HttpTransport transport) throws IOException {
        final ArgumentCaptor<HttpRequest> captor = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).execute(captor.capture());
        return captor.getValue();
    }

    public static String line(final HttpRequest request) {
        return request.method() + " " + request.uri().getRawPath();
    }

    public static String bodyText(final HttpRequest request) {
        return request.mapBody(bytes -> new String(bytes, StandardCharsets.UTF_8), () -> "");
    }

    public static void verifyNoRequest(final HttpTransport transport) throws IOException {
        verify(transport, never()).execute(any());
    }
}
