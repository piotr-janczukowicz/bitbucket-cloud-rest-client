package io.github.piotr_janczukowicz.bitbucket.cloud.api;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketClient;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.source.BitbucketListDirectoryContentsFilterBuilder;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.source.BitbucketSourceApi;
import io.github.piotr_janczukowicz.bitbucket.test.BitbucketApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.test.http.StubHttpServer.RecordedRequest;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class BitbucketCloudPathsIntegrationTest {

    private static final String DIRECTORY = "/2.0/repositories/ws/repo/src/abc123/docs/a";
    private static final String ROOT = "/2.0/repositories/ws/repo/src/abc123/";

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    @Test
    void listDirectoryContents_shouldSendTheSlashes_whenThePathHasSegments() throws Exception {
        HTTP.stub(GET, DIRECTORY, BitbucketApiStubSupport.okJson("{\"values\":[]}"));

        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            new BitbucketSourceApi(BitbucketCaller.of(client)).listDirectoryContents("ws", "repo", "abc123", "docs/a");
        }

        assertThat(HTTP.requests()).extracting(RecordedRequest::path).containsExactly(DIRECTORY);
    }

    @Test
    void listDirectoryContents_shouldEndThePathInASlash_whenThePathIsLeftOut() throws Exception {
        HTTP.stub(GET, ROOT, BitbucketApiStubSupport.okJson("{\"values\":[]}"));

        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            new BitbucketSourceApi(BitbucketCaller.of(client))
                    .listDirectoryContents(
                            "ws",
                            "repo",
                            "abc123",
                            BitbucketListDirectoryContentsFilterBuilder.builder()
                                    .maxDepth(2)
                                    .build());
        }

        assertSoftly(softly -> {
            softly.assertThat(HTTP.requests()).extracting(RecordedRequest::path).containsExactly(ROOT);
            softly.assertThat(HTTP.requests())
                    .extracting(RecordedRequest::rawQuery)
                    .containsExactly("max_depth=2&pagelen=100");
        });
    }
}
