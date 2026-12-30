package io.github.piotr_janczukowicz.bitbucket.cloud.api.source;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketClient;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketNotFoundException;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommitFile;
import io.github.piotr_janczukowicz.bitbucket.test.BitbucketApiStubSupport;
import io.github.piotr_janczukowicz.http.MultipartFormData;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.io.TempDir;

@IntegrationTest
class BitbucketSourceApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<BitbucketSourceApi, R> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            return request.apply(new BitbucketSourceApi(BitbucketCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<BitbucketSourceApi> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            request.accept(new BitbucketSourceApi(BitbucketCaller.of(client)));
        }
    }

    @Test
    void listFileHistory_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedFiles page = BitbucketPaginatedFilesBuilder.builder(
                        SourceCatalogFixtures.paginatedFiles())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/filehistory/commit/path",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketCommitFile> items = call(api ->
                api.listFileHistory("workspace", "repo_slug", "commit", "path").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/filehistory/commit/path");
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/filehistory/commit/path", "pagelen", "100");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/filehistory/commit/path", "renames");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/filehistory/commit/path", "q");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/filehistory/commit/path", "sort");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/filehistory/commit/path");
    }

    @Test
    void listFileHistory_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP)
                + "/2.0/repositories/workspace/repo_slug/filehistory/commit/path?page=2";
        final BitbucketPaginatedFiles last = BitbucketPaginatedFilesBuilder.builder(
                        SourceCatalogFixtures.paginatedFiles())
                .next(null)
                .build();
        final BitbucketPaginatedFiles first =
                BitbucketPaginatedFilesBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/filehistory/commit/path",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketCommitFile> items = call(api ->
                api.listFileHistory("workspace", "repo_slug", "commit", "path").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/filehistory/commit/path", 2);
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/filehistory/commit/path", "page", "2");
    }

    @Test
    void listRootDirectoryOfMainBranch_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedTreeEntries page = BitbucketPaginatedTreeEntriesBuilder.builder(
                        SourceCatalogFixtures.paginatedTreeEntries())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/src",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketTreeEntry> items = call(api ->
                api.listRootDirectoryOfMainBranch("workspace", "repo_slug").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/src");
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/src", "pagelen", "100");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/src");
    }

    @Test
    void listRootDirectoryOfMainBranch_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP) + "/2.0/repositories/workspace/repo_slug/src?page=2";
        final BitbucketPaginatedTreeEntries last = BitbucketPaginatedTreeEntriesBuilder.builder(
                        SourceCatalogFixtures.paginatedTreeEntries())
                .next(null)
                .build();
        final BitbucketPaginatedTreeEntries first =
                BitbucketPaginatedTreeEntriesBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/src",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketTreeEntry> items = call(api ->
                api.listRootDirectoryOfMainBranch("workspace", "repo_slug").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/src", 2);
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/src", "page", "2");
    }

    @Test
    void createCommitByUploadingFile_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/2.0/repositories/workspace/repo_slug/src", BitbucketApiStubSupport.noContent());

        run(api -> api.createCommitByUploadingFile(
                "workspace",
                "repo_slug",
                MultipartFormData.builder().text("field", "value").build()));

        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/src");
        HTTP.verifyNoQueryParam(POST, "/2.0/repositories/workspace/repo_slug/src", "message");
        HTTP.verifyNoQueryParam(POST, "/2.0/repositories/workspace/repo_slug/src", "author");
        HTTP.verifyNoQueryParam(POST, "/2.0/repositories/workspace/repo_slug/src", "parents");
        HTTP.verifyNoQueryParam(POST, "/2.0/repositories/workspace/repo_slug/src", "files");
        HTTP.verifyNoQueryParam(POST, "/2.0/repositories/workspace/repo_slug/src", "branch");
    }

    @Test
    void createCommitByUploadingFile_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/2.0/repositories/workspace/repo_slug/src", BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketSourceApi> request = api -> api.createCommitByUploadingFile(
                "workspace",
                "repo_slug",
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/src");
    }

    @Test
    void createCommitByUploadingFileWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/2.0/repositories/workspace/repo_slug/src", BitbucketApiStubSupport.noContent());

        run(api -> api.createCommitByUploadingFile("workspace", "repo_slug"));

        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/src");
        HTTP.verifyNoQueryParam(POST, "/2.0/repositories/workspace/repo_slug/src", "message");
        HTTP.verifyNoQueryParam(POST, "/2.0/repositories/workspace/repo_slug/src", "author");
        HTTP.verifyNoQueryParam(POST, "/2.0/repositories/workspace/repo_slug/src", "parents");
        HTTP.verifyNoQueryParam(POST, "/2.0/repositories/workspace/repo_slug/src", "files");
        HTTP.verifyNoQueryParam(POST, "/2.0/repositories/workspace/repo_slug/src", "branch");
        HTTP.verifyAbsentBody(POST, "/2.0/repositories/workspace/repo_slug/src");
    }

    @Test
    void createCommitByUploadingFileWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/2.0/repositories/workspace/repo_slug/src", BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketSourceApi> request = api -> api.createCommitByUploadingFile("workspace", "repo_slug");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/src");
    }

    @Test
    void listDirectoryContents_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedTreeEntries page = BitbucketPaginatedTreeEntriesBuilder.builder(
                        SourceCatalogFixtures.paginatedTreeEntries())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/src/commit/path",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketTreeEntry> items =
                call(api -> api.listDirectoryContents("workspace", "repo_slug", "commit", "path")
                        .all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/src/commit/path");
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/src/commit/path", "pagelen", "100");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/src/commit/path", "q");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/src/commit/path", "sort");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/src/commit/path", "max_depth");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/src/commit/path");
    }

    @Test
    void listDirectoryContents_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next =
                BitbucketApiStubSupport.baseUrl(HTTP) + "/2.0/repositories/workspace/repo_slug/src/commit/path?page=2";
        final BitbucketPaginatedTreeEntries last = BitbucketPaginatedTreeEntriesBuilder.builder(
                        SourceCatalogFixtures.paginatedTreeEntries())
                .next(null)
                .build();
        final BitbucketPaginatedTreeEntries first =
                BitbucketPaginatedTreeEntriesBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/src/commit/path",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketTreeEntry> items =
                call(api -> api.listDirectoryContents("workspace", "repo_slug", "commit", "path")
                        .all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/src/commit/path", 2);
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/src/commit/path", "page", "2");
    }

    @Test
    void listDirectoryContentsWithoutPath_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedTreeEntries page = BitbucketPaginatedTreeEntriesBuilder.builder(
                        SourceCatalogFixtures.paginatedTreeEntries())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/src/commit/",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketTreeEntry> items = call(api ->
                api.listDirectoryContents("workspace", "repo_slug", "commit").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/src/commit/");
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/src/commit/", "pagelen", "100");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/src/commit/", "q");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/src/commit/", "sort");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/src/commit/", "max_depth");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/src/commit/");
    }

    @Test
    void listDirectoryContentsWithoutPath_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next =
                BitbucketApiStubSupport.baseUrl(HTTP) + "/2.0/repositories/workspace/repo_slug/src/commit/?page=2";
        final BitbucketPaginatedTreeEntries last = BitbucketPaginatedTreeEntriesBuilder.builder(
                        SourceCatalogFixtures.paginatedTreeEntries())
                .next(null)
                .build();
        final BitbucketPaginatedTreeEntries first =
                BitbucketPaginatedTreeEntriesBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/src/commit/",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketTreeEntry> items = call(api ->
                api.listDirectoryContents("workspace", "repo_slug", "commit").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/src/commit/", 2);
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/src/commit/", "page", "2");
    }

    @Test
    void getRawContent_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/src/commit/file_path",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.getRawContent("workspace", "repo_slug", "commit", "file_path", out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/src/commit/file_path");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/src/commit/file_path");
        HTTP.verifyHeader(GET, "/2.0/repositories/workspace/repo_slug/src/commit/file_path", "Accept", "*/*");
    }

    @Test
    void getRawContent_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory) throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/src/commit/file_path",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final Path target = directory.resolve("download.bin");

        final Path written = call(api -> api.getRawContent("workspace", "repo_slug", "commit", "file_path", target));

        assertThat(written).hasBinaryContent(new byte[] {1, 2, 3});
    }
}
