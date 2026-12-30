package io.github.piotr_janczukowicz.bitbucket.cloud.api;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketClient;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketFlavor;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.generic.BitbucketGenericApi;
import io.github.piotr_janczukowicz.bitbucket.test.BitbucketApiTestClients;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.net.URI;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketCloudFlavorTest {

    private static final String MESSAGE =
            "this API is for Bitbucket Cloud; the client is configured for Bitbucket Data Center";

    private final HttpTransport transport = HttpTransportMocks.mock();

    private BitbucketClient dataCenterClient() {
        return BitbucketApiTestClients.client(
                transport, URI.create("https://bitbucket.example.test/"), BitbucketFlavor.DATA_CENTER);
    }

    @Test
    void of_shouldRefuseTheFirstApi_whenTheClientIsDataCenter() throws Exception {
        final Bitbucket facade = Bitbucket.of(dataCenterClient());

        final Throwable thrown = catchThrowable(facade::addon);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(MESSAGE);
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void genericApi_shouldRefuseTheCaller_whenTheClientIsDataCenter() throws Exception {
        final BitbucketCaller caller = BitbucketCaller.of(dataCenterClient());

        final Throwable thrown = catchThrowable(() -> new BitbucketGenericApi(caller));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(MESSAGE);
        BitbucketApiTestClients.verifyNoRequest(transport);
    }
}
