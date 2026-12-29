package io.github.piotr_janczukowicz.bitbucket.cloud.api.downloads;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketClient;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketNotFoundException;
import io.github.piotr_janczukowicz.bitbucket.test.BitbucketApiStubSupport;
import io.github.piotr_janczukowicz.http.MultipartFormData;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URI;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class BitbucketDownloadsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<BitbucketDownloadsApi, R> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            return request.apply(new BitbucketDownloadsApi(BitbucketCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<BitbucketDownloadsApi> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            request.accept(new BitbucketDownloadsApi(BitbucketCaller.of(client)));
        }
    }

    @Test
    void getDownloadArtifacts_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(GET, "/2.0/repositories/workspace/repo_slug/downloads", BitbucketApiStubSupport.okJson("echo hi"));

        final String text = call(api -> api.getDownloadArtifacts("workspace", "repo_slug"));

        assertThat(text).isEqualTo("echo hi");
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/downloads");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/downloads");
        HTTP.verifyHeader(
                GET, "/2.0/repositories/workspace/repo_slug/downloads", "Accept", "application/json, */*;q=0.1");
    }

    @Test
    void createDownloadArtifact_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/2.0/repositories/workspace/repo_slug/downloads", BitbucketApiStubSupport.noContent());

        run(api -> api.createDownloadArtifact(
                "workspace",
                "repo_slug",
                MultipartFormData.builder().text("field", "value").build()));

        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/downloads");
    }

    @Test
    void createDownloadArtifact_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/2.0/repositories/workspace/repo_slug/downloads", BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketDownloadsApi> request = api -> api.createDownloadArtifact(
                "workspace",
                "repo_slug",
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/downloads");
    }

    @Test
    void getDownloadArtifactLink_shouldReturnTheLocation_whenResponseIsARedirect() throws Exception {
        HTTP.stubRedirect(
                "/2.0/repositories/workspace/repo_slug/downloads/filename",
                "https://bitbucket.example.test/files/1",
                302);

        final URI location = call(api -> api.getDownloadArtifactLink("workspace", "repo_slug", "filename"));

        assertThat(location).hasToString("https://bitbucket.example.test/files/1");
    }

    @Test
    void getDownloadArtifactLink_shouldWriteTheBytes_whenTheRedirectLeadsToAFile() throws Exception {
        HTTP.stubRedirect(
                "/2.0/repositories/workspace/repo_slug/downloads/filename",
                HTTP.uri("/redirected.bin").toString(),
                302);
        HTTP.stub(GET, "/redirected.bin", StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.getDownloadArtifactLink("workspace", "repo_slug", "filename", out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/redirected.bin");
        HTTP.verifyHeader(GET, "/redirected.bin", "Accept", "*/*");
    }

    @Test
    void deleteDownloadArtifact_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/downloads/filename",
                BitbucketApiStubSupport.noContent());

        run(api -> api.deleteDownloadArtifact("workspace", "repo_slug", "filename"));

        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/downloads/filename");
        HTTP.verifyAbsentBody(DELETE, "/2.0/repositories/workspace/repo_slug/downloads/filename");
    }

    @Test
    void deleteDownloadArtifact_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE, "/2.0/repositories/workspace/repo_slug/downloads/filename", BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketDownloadsApi> request =
                api -> api.deleteDownloadArtifact("workspace", "repo_slug", "filename");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/downloads/filename");
    }
}
