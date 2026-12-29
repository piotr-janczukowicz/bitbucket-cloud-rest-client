package io.github.piotr_janczukowicz.bitbucket.cloud.api;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketClient;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.commits.BitbucketCommitsApi;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.source.BitbucketSourceApi;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.users.BitbucketUsersApi;
import io.github.piotr_janczukowicz.bitbucket.test.BitbucketApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class BitbucketCloudAnswersIntegrationTest {

    private static final String ACCEPT = "Accept";
    private static final String FILE = "/2.0/repositories/ws/repo/src/abc123/docs/a/b.md";
    private static final String DIFF = "/2.0/repositories/ws/repo/diff/abc123";
    private static final String EMAILS = "/2.0/user/emails";

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    @Test
    void getRawContent_shouldWriteTheBytesOfTheFile_whenTheAnswerIsNotJson() throws Exception {
        final byte[] file = {'#', ' ', (byte) 0xC3, (byte) 0x28, 0};
        HTTP.stub(
                GET,
                FILE,
                StubHttpServer.status(200)
                        .header("Content-Type", "text/markdown")
                        .body(file));

        final ByteArrayOutputStream out = new ByteArrayOutputStream();
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            new BitbucketSourceApi(BitbucketCaller.of(client))
                    .getRawContent("ws", "repo", "abc123", "docs/a/b.md", out);
        }

        assertSoftly(softly -> {
            softly.assertThat(out.toByteArray()).isEqualTo(file);
            softly.assertThat(HTTP.requests())
                    .singleElement()
                    .satisfies(
                            request -> softly.assertThat(request.header(ACCEPT)).contains("*/*"));
        });
    }

    @Test
    void getDiffBetweenCommits_shouldAskForText_whenTheAnswerIsARawDiff() throws Exception {
        final String diff = "diff --git a/a b/a\n";
        HTTP.stub(
                GET,
                DIFF,
                StubHttpServer.status(200)
                        .header("Content-Type", "text/plain")
                        .body(diff.getBytes(StandardCharsets.UTF_8)));

        final String text;
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            text = new BitbucketCommitsApi(BitbucketCaller.of(client)).getDiffBetweenCommits("ws", "repo", "abc123");
        }

        assertSoftly(softly -> {
            softly.assertThat(text).isEqualTo(diff);
            softly.assertThat(HTTP.requests())
                    .singleElement()
                    .satisfies(
                            request -> softly.assertThat(request.header(ACCEPT)).contains("text/plain, */*;q=0.1"));
        });
    }

    @Test
    void getEmailAddressesForCurrentUser_shouldReturnTheBodyAsText_whenTheAnswerIsJson() throws Exception {
        final String body = "{\"values\":[{\"email\":\"a@example.com\"}]}";
        HTTP.stub(GET, EMAILS, BitbucketApiStubSupport.okJson(body));

        final String text;
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            text = new BitbucketUsersApi(BitbucketCaller.of(client)).getEmailAddressesForCurrentUser();
        }

        assertSoftly(softly -> {
            softly.assertThat(text).isEqualTo(body);
            softly.assertThat(HTTP.requests())
                    .singleElement()
                    .satisfies(request ->
                            softly.assertThat(request.header(ACCEPT)).contains("application/json, */*;q=0.1"));
        });
    }
}
