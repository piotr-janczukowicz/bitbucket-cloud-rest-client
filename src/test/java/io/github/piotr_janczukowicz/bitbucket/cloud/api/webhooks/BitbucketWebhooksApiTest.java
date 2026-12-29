package io.github.piotr_janczukowicz.bitbucket.cloud.api.webhooks;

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
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketWebhooksApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private BitbucketWebhooksApi api() {
        return new BitbucketWebhooksApi(BitbucketApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new BitbucketWebhooksApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listHookEvents_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketSubjectTypes.class, "subject-types.json")));

        final BitbucketSubjectTypes result = api().listHookEvents();
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(WebhooksCatalogFixtures.subjectTypes());
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("GET /2.0/hook_events");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void listHookEvents_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().listHookEvents());

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void listHookEventsForResource_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedHookEvents.class, "paginated-hook-events.json")));

        final BitbucketPage<BitbucketHookEvent> page =
                api().listHookEventsForResource(BitbucketListHookEventsForResourceSubjectType.REPOSITORY);
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            WebhooksCatalogFixtures.paginatedHookEvents().values());
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("GET /2.0/hook_events/repository");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listHookEventsForResource_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedHookEvents.class, "paginated-hook-events.json")));

        final BitbucketPage<BitbucketHookEvent> page = api().listHookEventsForResource(
                        BitbucketListHookEventsForResourceSubjectType.REPOSITORY, BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            WebhooksCatalogFixtures.paginatedHookEvents().values());
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("GET /2.0/hook_events/repository");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listHookEventsForResource_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketWebhooksApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listHookEventsForResource(BitbucketListHookEventsForResourceSubjectType.REPOSITORY, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }
}
