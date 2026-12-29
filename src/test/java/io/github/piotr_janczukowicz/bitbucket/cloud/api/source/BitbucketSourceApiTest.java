package io.github.piotr_janczukowicz.bitbucket.cloud.api.source;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketNotFoundException;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommitFile;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPage;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPageRequest;
import io.github.piotr_janczukowicz.bitbucket.test.BitbucketApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.HttpStreamResponse;
import io.github.piotr_janczukowicz.http.MultipartFormData;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.ArgumentCaptor;

@UnitTest
class BitbucketSourceApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private BitbucketSourceApi api() {
        return new BitbucketSourceApi(BitbucketApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new BitbucketSourceApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listFileHistory_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketPaginatedFiles.class, "paginated-files.json")));

        final BitbucketPage<BitbucketCommitFile> page =
                api().listFileHistory("workspace", "repo_slug", "commit", "path");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SourceCatalogFixtures.paginatedFiles().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/filehistory/commit/path");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listFileHistory_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketPaginatedFiles.class, "paginated-files.json")));

        final BitbucketPage<BitbucketCommitFile> page = api().listFileHistory(
                        "workspace", "repo_slug", "commit", "path", SourceCatalogFixtures.listFileHistoryFilter());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SourceCatalogFixtures.paginatedFiles().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/filehistory/commit/path");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
            softly.assertThat(request.uri()).hasParameter("renames", "renames");
        });
    }

    @Test
    void listFileHistory_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketPaginatedFiles.class, "paginated-files.json")));

        final BitbucketPage<BitbucketCommitFile> page =
                api().listFileHistory("workspace", "repo_slug", "commit", "path", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SourceCatalogFixtures.paginatedFiles().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/filehistory/commit/path");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listFileHistory_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketPaginatedFiles.class, "paginated-files.json")));

        final BitbucketPage<BitbucketCommitFile> page = api().listFileHistory(
                        "workspace",
                        "repo_slug",
                        "commit",
                        "path",
                        SourceCatalogFixtures.listFileHistoryFilter(),
                        BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SourceCatalogFixtures.paginatedFiles().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/filehistory/commit/path");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
            softly.assertThat(request.uri()).hasParameter("renames", "renames");
        });
    }

    @Test
    void listFileHistory_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final BitbucketSourceApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.listFileHistory("workspace", "repo_slug", "commit", "path", (BitbucketListFileHistoryFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listFileHistory_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketSourceApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listFileHistory("workspace", "repo_slug", "commit", "path", (BitbucketPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listFileHistory_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSourceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listFileHistory(value, "repo_slug", "commit", "path"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRootDirectoryOfMainBranch_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedTreeEntries.class, "paginated-tree-entries.json")));

        final BitbucketPage<BitbucketTreeEntry> page = api().listRootDirectoryOfMainBranch("workspace", "repo_slug");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SourceCatalogFixtures.paginatedTreeEntries().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/src");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listRootDirectoryOfMainBranch_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedTreeEntries.class, "paginated-tree-entries.json")));

        final BitbucketPage<BitbucketTreeEntry> page =
                api().listRootDirectoryOfMainBranch("workspace", "repo_slug", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SourceCatalogFixtures.paginatedTreeEntries().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/src");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listRootDirectoryOfMainBranch_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketSourceApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listRootDirectoryOfMainBranch("workspace", "repo_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRootDirectoryOfMainBranch_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSourceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRootDirectoryOfMainBranch(value, "repo_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createCommitByUploadingFile_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().createCommitByUploadingFile(
                        "workspace",
                        "repo_slug",
                        MultipartFormData.builder().text("field", "value").build());

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/repositories/workspace/repo_slug/src");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("name=\"field\"");
        });
    }

    @Test
    void createCommitByUploadingFile_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createCommitByUploadingFile(
                        "workspace",
                        "repo_slug",
                        MultipartFormData.builder().text("field", "value").build()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void createCommitByUploadingFile_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().createCommitByUploadingFile(
                        "workspace",
                        "repo_slug",
                        MultipartFormData.builder().text("field", "value").build(),
                        SourceCatalogFixtures.createCommitByUploadingFileFilter());

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertThat(request.uri()).hasParameter("message", "message");
    }

    @Test
    void createCommitByUploadingFile_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final BitbucketSourceApi api = api();
        final MultipartFormData form =
                MultipartFormData.builder().text("field", "value").build();

        final Throwable thrown =
                catchThrowable(() -> api.createCommitByUploadingFile("workspace", "repo_slug", form, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createCommitByUploadingFile_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSourceApi api = api();
        final MultipartFormData form =
                MultipartFormData.builder().text("field", "value").build();

        final Throwable thrown = catchThrowable(() -> api.createCommitByUploadingFile(value, "repo_slug", form));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createCommitByUploadingFileWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().createCommitByUploadingFile("workspace", "repo_slug");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/repositories/workspace/repo_slug/src");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createCommitByUploadingFileWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createCommitByUploadingFile("workspace", "repo_slug"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void createCommitByUploadingFileWithoutBody_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().createCommitByUploadingFile(
                        "workspace", "repo_slug", SourceCatalogFixtures.createCommitByUploadingFileFilter());

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertThat(request.uri()).hasParameter("message", "message");
    }

    @Test
    void createCommitByUploadingFileWithoutBody_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final BitbucketSourceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createCommitByUploadingFile(
                "workspace", "repo_slug", (BitbucketCreateCommitByUploadingFileFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createCommitByUploadingFileWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketSourceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createCommitByUploadingFile(value, "repo_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listDirectoryContents_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedTreeEntries.class, "paginated-tree-entries.json")));

        final BitbucketPage<BitbucketTreeEntry> page =
                api().listDirectoryContents("workspace", "repo_slug", "commit", "path");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SourceCatalogFixtures.paginatedTreeEntries().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/src/commit/path");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listDirectoryContents_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedTreeEntries.class, "paginated-tree-entries.json")));

        final BitbucketPage<BitbucketTreeEntry> page = api().listDirectoryContents(
                        "workspace",
                        "repo_slug",
                        "commit",
                        "path",
                        SourceCatalogFixtures.listDirectoryContentsFilter());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SourceCatalogFixtures.paginatedTreeEntries().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/src/commit/path");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
            softly.assertThat(request.uri()).hasParameter("q", "q");
        });
    }

    @Test
    void listDirectoryContents_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedTreeEntries.class, "paginated-tree-entries.json")));

        final BitbucketPage<BitbucketTreeEntry> page =
                api().listDirectoryContents("workspace", "repo_slug", "commit", "path", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SourceCatalogFixtures.paginatedTreeEntries().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/src/commit/path");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listDirectoryContents_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedTreeEntries.class, "paginated-tree-entries.json")));

        final BitbucketPage<BitbucketTreeEntry> page = api().listDirectoryContents(
                        "workspace",
                        "repo_slug",
                        "commit",
                        "path",
                        SourceCatalogFixtures.listDirectoryContentsFilter(),
                        BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SourceCatalogFixtures.paginatedTreeEntries().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/src/commit/path");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
            softly.assertThat(request.uri()).hasParameter("q", "q");
        });
    }

    @Test
    void listDirectoryContents_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final BitbucketSourceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listDirectoryContents(
                "workspace", "repo_slug", "commit", "path", (BitbucketListDirectoryContentsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listDirectoryContents_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketSourceApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.listDirectoryContents("workspace", "repo_slug", "commit", "path", (BitbucketPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listDirectoryContents_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSourceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listDirectoryContents(value, "repo_slug", "commit", "path"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listDirectoryContentsWithoutPath_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedTreeEntries.class, "paginated-tree-entries.json")));

        final BitbucketPage<BitbucketTreeEntry> page = api().listDirectoryContents("workspace", "repo_slug", "commit");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SourceCatalogFixtures.paginatedTreeEntries().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/src/commit/");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listDirectoryContentsWithoutPath_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedTreeEntries.class, "paginated-tree-entries.json")));

        final BitbucketPage<BitbucketTreeEntry> page = api().listDirectoryContents(
                        "workspace", "repo_slug", "commit", SourceCatalogFixtures.listDirectoryContentsFilter());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SourceCatalogFixtures.paginatedTreeEntries().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/src/commit/");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
            softly.assertThat(request.uri()).hasParameter("q", "q");
        });
    }

    @Test
    void listDirectoryContentsWithoutPath_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedTreeEntries.class, "paginated-tree-entries.json")));

        final BitbucketPage<BitbucketTreeEntry> page =
                api().listDirectoryContents("workspace", "repo_slug", "commit", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SourceCatalogFixtures.paginatedTreeEntries().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/src/commit/");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listDirectoryContentsWithoutPath_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedTreeEntries.class, "paginated-tree-entries.json")));

        final BitbucketPage<BitbucketTreeEntry> page = api().listDirectoryContents(
                        "workspace",
                        "repo_slug",
                        "commit",
                        SourceCatalogFixtures.listDirectoryContentsFilter(),
                        BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SourceCatalogFixtures.paginatedTreeEntries().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/src/commit/");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
            softly.assertThat(request.uri()).hasParameter("q", "q");
        });
    }

    @Test
    void listDirectoryContentsWithoutPath_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final BitbucketSourceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listDirectoryContents(
                "workspace", "repo_slug", "commit", (BitbucketListDirectoryContentsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listDirectoryContentsWithoutPath_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketSourceApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listDirectoryContents("workspace", "repo_slug", "commit", (BitbucketPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listDirectoryContentsWithoutPath_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSourceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listDirectoryContents(value, "repo_slug", "commit"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRawContent_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        final long written = api().getRawContent("workspace", "repo_slug", "commit", "file_path", out);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).isEqualTo(3L);
            softly.assertThat(out).hasToString("abc");
            softly.assertThat(captured.getValue().headers().get("Accept")).contains("*/*");
        });
    }

    @Test
    void getRawContent_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory) throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final Path target = directory.resolve("download.bin");

        final Path written = api().getRawContent("workspace", "repo_slug", "commit", "file_path", target);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).hasContent("abc");
            softly.assertThat(captured.getValue().headers().get("Accept")).contains("*/*");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRawContent_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSourceApi api = api();
        final OutputStream out = OutputStream.nullOutputStream();

        final Throwable thrown =
                catchThrowable(() -> api.getRawContent(value, "repo_slug", "commit", "file_path", out));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }
}
