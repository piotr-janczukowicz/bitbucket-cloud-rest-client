package io.github.piotr_janczukowicz.bitbucket.cloud.api.webhooks;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketClient;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketNotFoundException;
import io.github.piotr_janczukowicz.bitbucket.test.BitbucketApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class BitbucketWebhooksApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<BitbucketWebhooksApi, R> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            return request.apply(new BitbucketWebhooksApi(BitbucketCaller.of(client)));
        }
    }

    @Test
    void listHookEvents_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/hook_events",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketSubjectTypes.class, "subject-types.json")));

        final BitbucketSubjectTypes result = call(BitbucketWebhooksApi::listHookEvents);

        assertThat(result).isEqualTo(WebhooksCatalogFixtures.subjectTypes());
        HTTP.verifyRequested(GET, "/2.0/hook_events");
        HTTP.verifyAbsentBody(GET, "/2.0/hook_events");
    }

    @Test
    void listHookEvents_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/2.0/hook_events", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketWebhooksApi, Object> request = BitbucketWebhooksApi::listHookEvents;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(GET, "/2.0/hook_events");
    }

    @Test
    void listHookEventsForResource_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedHookEvents page = BitbucketPaginatedHookEventsBuilder.builder(
                        WebhooksCatalogFixtures.paginatedHookEvents())
                .next(null)
                .build();
        HTTP.stub(
                GET, "/2.0/hook_events/repository", BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketHookEvent> items =
                call(api -> api.listHookEventsForResource(BitbucketListHookEventsForResourceSubjectType.REPOSITORY)
                        .all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/hook_events/repository");
        HTTP.verifyQueryParam(GET, "/2.0/hook_events/repository", "pagelen", "100");
        HTTP.verifyAbsentBody(GET, "/2.0/hook_events/repository");
    }

    @Test
    void listHookEventsForResource_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP) + "/2.0/hook_events/repository?page=2";
        final BitbucketPaginatedHookEvents last = BitbucketPaginatedHookEventsBuilder.builder(
                        WebhooksCatalogFixtures.paginatedHookEvents())
                .next(null)
                .build();
        final BitbucketPaginatedHookEvents first =
                BitbucketPaginatedHookEventsBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/hook_events/repository",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketHookEvent> items =
                call(api -> api.listHookEventsForResource(BitbucketListHookEventsForResourceSubjectType.REPOSITORY)
                        .all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/hook_events/repository", 2);
        HTTP.verifyQueryParam(GET, "/2.0/hook_events/repository", "page", "2");
    }
}
