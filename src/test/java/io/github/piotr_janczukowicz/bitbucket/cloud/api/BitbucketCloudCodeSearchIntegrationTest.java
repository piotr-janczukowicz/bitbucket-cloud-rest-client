package io.github.piotr_janczukowicz.bitbucket.cloud.api;

import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketClient;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces.BitbucketSearchCodePagination;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces.BitbucketSearchCodePayload;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces.BitbucketSearchCodeQuery;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces.BitbucketSearchCodeResponse;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces.BitbucketWorkspacesApi;
import io.github.piotr_janczukowicz.bitbucket.test.BitbucketApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class BitbucketCloudCodeSearchIntegrationTest {

    private static final String SEARCH = "/2.0/workspaces/ws/codesearch";

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    @Test
    void searchCode_shouldSendTheBodyAndReadOnePage_whenACursorIsGiven() throws Exception {
        HTTP.stub(
                POST,
                SEARCH,
                BitbucketApiStubSupport.okJson(
                        "{\"id\":\"r1\",\"pagination\":{\"next_cursor\":\"c2\",\"has_more\":true}}"));
        final BitbucketSearchCodePayload payload = new BitbucketSearchCodePayload(
                new BitbucketSearchCodeQuery("needle", null), null, "req-1", new BitbucketSearchCodePagination("c1"));

        final BitbucketSearchCodeResponse response;
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            response = new BitbucketWorkspacesApi(BitbucketCaller.of(client)).searchCode("ws", payload);
        }

        assertSoftly(softly -> {
            softly.assertThat(response.id()).isEqualTo("r1");
            softly.assertThat(response.pagination().nextCursor()).isEqualTo("c2");
            softly.assertThat(response.pagination().hasMore()).isTrue();
        });
        HTTP.verifyBody(
                POST,
                SEARCH,
                "{\"query\":{\"search_term\":\"needle\"},\"request_id\":\"req-1\",\"pagination\":{\"next_cursor\":\"c1\"}}");
    }
}
