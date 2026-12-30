package io.github.piotr_janczukowicz.bitbucket.cloud.api.snippets;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketNotFoundException;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedAccounts;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippet;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippetComment;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippetCommit;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.CommonCatalogFixtures;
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
import java.net.URI;
import java.nio.file.Path;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.ArgumentCaptor;

@UnitTest
class BitbucketSnippetsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private BitbucketSnippetsApi api() {
        return new BitbucketSnippetsApi(BitbucketApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new BitbucketSnippetsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void createSnippet_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketSnippet.class, "snippet.json")));

        final BitbucketSnippet result = api().createSnippet(SnippetsCatalogFixtures.createSnippetPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.snippet());
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("POST /2.0/snippets");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createSnippet_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().createSnippet(SnippetsCatalogFixtures.createSnippetPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void createSnippet_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketSnippetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createSnippet((BitbucketCreateSnippetPayload) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createSnippetWithForm_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketSnippet.class, "snippet.json")));

        final BitbucketSnippet result = api().createSnippet(
                        MultipartFormData.builder().text("field", "value").build());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.snippet());
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("POST /2.0/snippets");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("name=\"field\"");
        });
    }

    @Test
    void createSnippetWithForm_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createSnippet(
                        MultipartFormData.builder().text("field", "value").build()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void listSnippetsInWorkspace_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedSnippets.class, "paginated-snippets.json")));

        final BitbucketPage<BitbucketSnippet> page = api().listSnippetsInWorkspace("workspace");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SnippetsCatalogFixtures.paginatedSnippets().values());
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("GET /2.0/snippets/workspace");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listSnippetsInWorkspace_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedSnippets.class, "paginated-snippets.json")));

        final BitbucketPage<BitbucketSnippet> page =
                api().listSnippetsInWorkspace("workspace", SnippetsCatalogFixtures.listSnippetsInWorkspaceFilter());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SnippetsCatalogFixtures.paginatedSnippets().values());
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("GET /2.0/snippets/workspace");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
            softly.assertThat(request.uri()).hasParameter("role", "owner");
        });
    }

    @Test
    void listSnippetsInWorkspace_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedSnippets.class, "paginated-snippets.json")));

        final BitbucketPage<BitbucketSnippet> page =
                api().listSnippetsInWorkspace("workspace", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SnippetsCatalogFixtures.paginatedSnippets().values());
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("GET /2.0/snippets/workspace");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listSnippetsInWorkspace_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedSnippets.class, "paginated-snippets.json")));

        final BitbucketPage<BitbucketSnippet> page = api().listSnippetsInWorkspace(
                        "workspace",
                        SnippetsCatalogFixtures.listSnippetsInWorkspaceFilter(),
                        BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SnippetsCatalogFixtures.paginatedSnippets().values());
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("GET /2.0/snippets/workspace");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
            softly.assertThat(request.uri()).hasParameter("role", "owner");
        });
    }

    @Test
    void listSnippetsInWorkspace_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final BitbucketSnippetsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listSnippetsInWorkspace("workspace", (BitbucketListSnippetsInWorkspaceFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSnippetsInWorkspace_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketSnippetsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listSnippetsInWorkspace("workspace", (BitbucketPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listSnippetsInWorkspace_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSnippetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listSnippetsInWorkspace(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createSnippetForWorkspace_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketSnippet.class, "snippet.json")));

        final BitbucketSnippet result = api().createSnippetForWorkspace(
                        "workspace", SnippetsCatalogFixtures.createSnippetForWorkspacePayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.snippet());
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("POST /2.0/snippets/workspace");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createSnippetForWorkspace_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createSnippetForWorkspace(
                        "workspace", SnippetsCatalogFixtures.createSnippetForWorkspacePayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void createSnippetForWorkspace_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketSnippetsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.createSnippetForWorkspace("workspace", (BitbucketCreateSnippetForWorkspacePayload) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createSnippetForWorkspace_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSnippetsApi api = api();
        final BitbucketCreateSnippetForWorkspacePayload payload =
                SnippetsCatalogFixtures.createSnippetForWorkspacePayload();

        final Throwable thrown = catchThrowable(() -> api.createSnippetForWorkspace(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createSnippetForWorkspaceWithForm_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketSnippet.class, "snippet.json")));

        final BitbucketSnippet result = api().createSnippetForWorkspace(
                        "workspace",
                        MultipartFormData.builder().text("field", "value").build());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.snippet());
            softly.assertThat(BitbucketApiTestClients.line(request)).isEqualTo("POST /2.0/snippets/workspace");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("name=\"field\"");
        });
    }

    @Test
    void createSnippetForWorkspaceWithForm_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createSnippetForWorkspace(
                        "workspace",
                        MultipartFormData.builder().text("field", "value").build()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createSnippetForWorkspaceWithForm_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSnippetsApi api = api();
        final MultipartFormData form =
                MultipartFormData.builder().text("field", "value").build();

        final Throwable thrown = catchThrowable(() -> api.createSnippetForWorkspace(value, form));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getSnippet_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketSnippet.class, "snippet.json")));

        final Optional<BitbucketSnippet> result = api().getSnippet("workspace", "encoded_id");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.snippet());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/snippets/workspace/encoded_id");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getSnippet_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketSnippet> result = api().getSnippet("workspace", "encoded_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getSnippet_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSnippetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getSnippet(value, "encoded_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateSnippet_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketSnippet.class, "snippet.json")));

        final BitbucketSnippet result =
                api().updateSnippet("workspace", "encoded_id", SnippetsCatalogFixtures.updateSnippetPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.snippet());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/snippets/workspace/encoded_id");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateSnippet_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().updateSnippet("workspace", "encoded_id", SnippetsCatalogFixtures.updateSnippetPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updateSnippet_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketSnippetsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.updateSnippet("workspace", "encoded_id", (BitbucketUpdateSnippetPayload) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateSnippet_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSnippetsApi api = api();
        final BitbucketUpdateSnippetPayload payload = SnippetsCatalogFixtures.updateSnippetPayload();

        final Throwable thrown = catchThrowable(() -> api.updateSnippet(value, "encoded_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateSnippetWithForm_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketSnippet.class, "snippet.json")));

        final BitbucketSnippet result = api().updateSnippet(
                        "workspace",
                        "encoded_id",
                        MultipartFormData.builder().text("field", "value").build());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.snippet());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/snippets/workspace/encoded_id");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("name=\"field\"");
        });
    }

    @Test
    void updateSnippetWithForm_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateSnippet(
                        "workspace",
                        "encoded_id",
                        MultipartFormData.builder().text("field", "value").build()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateSnippetWithForm_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSnippetsApi api = api();
        final MultipartFormData form =
                MultipartFormData.builder().text("field", "value").build();

        final Throwable thrown = catchThrowable(() -> api.updateSnippet(value, "encoded_id", form));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateSnippetWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketSnippet.class, "snippet.json")));

        final BitbucketSnippet result = api().updateSnippet("workspace", "encoded_id");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.snippet());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/snippets/workspace/encoded_id");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateSnippetWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateSnippet("workspace", "encoded_id"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateSnippetWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSnippetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateSnippet(value, "encoded_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteSnippet_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteSnippet("workspace", "encoded_id");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("DELETE /2.0/snippets/workspace/encoded_id");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteSnippet_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteSnippet("workspace", "encoded_id"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteSnippet_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSnippetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteSnippet(value, "encoded_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSnippetComments_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedSnippetComments.class, "paginated-snippet-comments.json")));

        final BitbucketPage<BitbucketSnippetComment> page = api().listSnippetComments("workspace", "encoded_id");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SnippetsCatalogFixtures.paginatedSnippetComments().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/snippets/workspace/encoded_id/comments");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listSnippetComments_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedSnippetComments.class, "paginated-snippet-comments.json")));

        final BitbucketPage<BitbucketSnippetComment> page = api().listSnippetComments(
                        "workspace", "encoded_id", SnippetsCatalogFixtures.listSnippetCommentsFilter());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SnippetsCatalogFixtures.paginatedSnippetComments().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/snippets/workspace/encoded_id/comments");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
            softly.assertThat(request.uri()).hasParameter("sort", "sort");
        });
    }

    @Test
    void listSnippetComments_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedSnippetComments.class, "paginated-snippet-comments.json")));

        final BitbucketPage<BitbucketSnippetComment> page =
                api().listSnippetComments("workspace", "encoded_id", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SnippetsCatalogFixtures.paginatedSnippetComments().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/snippets/workspace/encoded_id/comments");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listSnippetComments_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedSnippetComments.class, "paginated-snippet-comments.json")));

        final BitbucketPage<BitbucketSnippetComment> page = api().listSnippetComments(
                        "workspace",
                        "encoded_id",
                        SnippetsCatalogFixtures.listSnippetCommentsFilter(),
                        BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SnippetsCatalogFixtures.paginatedSnippetComments().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/snippets/workspace/encoded_id/comments");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
            softly.assertThat(request.uri()).hasParameter("sort", "sort");
        });
    }

    @Test
    void listSnippetComments_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final BitbucketSnippetsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listSnippetComments("workspace", "encoded_id", (BitbucketListSnippetCommentsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSnippetComments_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketSnippetsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listSnippetComments("workspace", "encoded_id", (BitbucketPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listSnippetComments_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSnippetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listSnippetComments(value, "encoded_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createSnippetComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketSnippetComment.class, "snippet-comment.json")));

        final BitbucketSnippetComment result = api().createSnippetComment(
                        "workspace", "encoded_id", SnippetsCatalogFixtures.createSnippetCommentPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.snippetComment());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/snippets/workspace/encoded_id/comments");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createSnippetComment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createSnippetComment(
                        "workspace", "encoded_id", SnippetsCatalogFixtures.createSnippetCommentPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void createSnippetComment_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketSnippetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createSnippetComment("workspace", "encoded_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createSnippetComment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSnippetsApi api = api();
        final BitbucketCreateSnippetCommentPayload payload = SnippetsCatalogFixtures.createSnippetCommentPayload();

        final Throwable thrown = catchThrowable(() -> api.createSnippetComment(value, "encoded_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getSnippetComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketSnippetComment.class, "snippet-comment.json")));

        final Optional<BitbucketSnippetComment> result =
                api().getSnippetComment("workspace", "encoded_id", 3_000_000_000L);
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.snippetComment());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/snippets/workspace/encoded_id/comments/3000000000");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getSnippetComment_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketSnippetComment> result =
                api().getSnippetComment("workspace", "encoded_id", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getSnippetComment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSnippetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getSnippetComment(value, "encoded_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateSnippetComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketSnippetComment.class, "snippet-comment.json")));

        final BitbucketSnippetComment result = api().updateSnippetComment(
                        "workspace",
                        "encoded_id",
                        3_000_000_000L,
                        SnippetsCatalogFixtures.updateSnippetCommentPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.snippetComment());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/snippets/workspace/encoded_id/comments/3000000000");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateSnippetComment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateSnippetComment(
                        "workspace",
                        "encoded_id",
                        3_000_000_000L,
                        SnippetsCatalogFixtures.updateSnippetCommentPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updateSnippetComment_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketSnippetsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateSnippetComment("workspace", "encoded_id", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateSnippetComment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSnippetsApi api = api();
        final BitbucketUpdateSnippetCommentPayload payload = SnippetsCatalogFixtures.updateSnippetCommentPayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateSnippetComment(value, "encoded_id", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteSnippetComment_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteSnippetComment("workspace", "encoded_id", 3_000_000_000L);

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("DELETE /2.0/snippets/workspace/encoded_id/comments/3000000000");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteSnippetComment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteSnippetComment("workspace", "encoded_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteSnippetComment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSnippetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteSnippetComment(value, "encoded_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSnippetChanges_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedSnippetCommits.class, "paginated-snippet-commits.json")));

        final BitbucketPage<BitbucketSnippetCommit> page = api().listSnippetChanges("workspace", "encoded_id");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SnippetsCatalogFixtures.paginatedSnippetCommits().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/snippets/workspace/encoded_id/commits");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listSnippetChanges_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedSnippetCommits.class, "paginated-snippet-commits.json")));

        final BitbucketPage<BitbucketSnippetCommit> page =
                api().listSnippetChanges("workspace", "encoded_id", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SnippetsCatalogFixtures.paginatedSnippetCommits().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/snippets/workspace/encoded_id/commits");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listSnippetChanges_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketSnippetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listSnippetChanges("workspace", "encoded_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listSnippetChanges_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSnippetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listSnippetChanges(value, "encoded_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPreviousSnippetChange_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketSnippetCommit.class, "snippet-commit.json")));

        final Optional<BitbucketSnippetCommit> result =
                api().getPreviousSnippetChange("workspace", "encoded_id", "revision");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.snippetCommit());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/snippets/workspace/encoded_id/commits/revision");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getPreviousSnippetChange_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketSnippetCommit> result =
                api().getPreviousSnippetChange("workspace", "encoded_id", "revision");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPreviousSnippetChange_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSnippetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getPreviousSnippetChange(value, "encoded_id", "revision"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getSnippetRawFileAtHead_shouldReturnTheLocation_whenResponseIsARedirect() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(302, null, "Location", "https://bitbucket.example.test/files/1"));

        final URI location = api().getSnippetRawFileAtHead("workspace", "encoded_id", "path");

        assertThat(location).hasToString("https://bitbucket.example.test/files/1");
    }

    @Test
    void getSnippetRawFileAtHead_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        final long written = api().getSnippetRawFileAtHead("workspace", "encoded_id", "path", out);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).isEqualTo(3L);
            softly.assertThat(out).hasToString("abc");
            softly.assertThat(captured.getValue().headers().get("Accept")).contains("*/*");
        });
    }

    @Test
    void getSnippetRawFileAtHead_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory)
            throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final Path target = directory.resolve("download.bin");

        final Path written = api().getSnippetRawFileAtHead("workspace", "encoded_id", "path", target);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).hasContent("abc");
            softly.assertThat(captured.getValue().headers().get("Accept")).contains("*/*");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getSnippetRawFileAtHead_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSnippetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getSnippetRawFileAtHead(value, "encoded_id", "path"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void isWatchingSnippet_shouldReturnTrue_whenTheResourceExists() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, null));

        final boolean exists = api().isWatchingSnippet("workspace", "encoded_id");

        assertThat(exists).isTrue();
    }

    @Test
    void isWatchingSnippet_shouldReturnFalse_whenTheResourceIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final boolean exists = api().isWatchingSnippet("workspace", "encoded_id");

        assertThat(exists).isFalse();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void isWatchingSnippet_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSnippetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.isWatchingSnippet(value, "encoded_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void watchSnippet_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().watchSnippet("workspace", "encoded_id");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/snippets/workspace/encoded_id/watch");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void watchSnippet_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().watchSnippet("workspace", "encoded_id"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void watchSnippet_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSnippetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.watchSnippet(value, "encoded_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void stopWatchingSnippet_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().stopWatchingSnippet("workspace", "encoded_id");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("DELETE /2.0/snippets/workspace/encoded_id/watch");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void stopWatchingSnippet_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().stopWatchingSnippet("workspace", "encoded_id"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void stopWatchingSnippet_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSnippetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.stopWatchingSnippet(value, "encoded_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listUsersWatchingSnippet_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedAccounts.class, "paginated-accounts.json")));

        final BitbucketPage<BitbucketAccount> page = api().listUsersWatchingSnippet("workspace", "encoded_id");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedAccounts().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/snippets/workspace/encoded_id/watchers");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listUsersWatchingSnippet_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketPaginatedAccounts.class, "paginated-accounts.json")));

        final BitbucketPage<BitbucketAccount> page =
                api().listUsersWatchingSnippet("workspace", "encoded_id", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CommonCatalogFixtures.paginatedAccounts().values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/snippets/workspace/encoded_id/watchers");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listUsersWatchingSnippet_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketSnippetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listUsersWatchingSnippet("workspace", "encoded_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listUsersWatchingSnippet_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSnippetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listUsersWatchingSnippet(value, "encoded_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPreviousRevisionOfSnippet_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketSnippet.class, "snippet.json")));

        final Optional<BitbucketSnippet> result =
                api().getPreviousRevisionOfSnippet("workspace", "encoded_id", "node_id");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.snippet());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/snippets/workspace/encoded_id/node_id");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getPreviousRevisionOfSnippet_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketSnippet> result =
                api().getPreviousRevisionOfSnippet("workspace", "encoded_id", "node_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPreviousRevisionOfSnippet_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSnippetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getPreviousRevisionOfSnippet(value, "encoded_id", "node_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updatePreviousRevisionOfSnippet_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketSnippet.class, "snippet.json")));

        final BitbucketSnippet result = api().updatePreviousRevisionOfSnippet(
                        "workspace",
                        "encoded_id",
                        "node_id",
                        SnippetsCatalogFixtures.updatePreviousRevisionOfSnippetPayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.snippet());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/snippets/workspace/encoded_id/node_id");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updatePreviousRevisionOfSnippet_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updatePreviousRevisionOfSnippet(
                        "workspace",
                        "encoded_id",
                        "node_id",
                        SnippetsCatalogFixtures.updatePreviousRevisionOfSnippetPayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updatePreviousRevisionOfSnippet_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketSnippetsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updatePreviousRevisionOfSnippet(
                "workspace", "encoded_id", "node_id", (BitbucketUpdatePreviousRevisionOfSnippetPayload) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updatePreviousRevisionOfSnippet_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSnippetsApi api = api();
        final BitbucketUpdatePreviousRevisionOfSnippetPayload payload =
                SnippetsCatalogFixtures.updatePreviousRevisionOfSnippetPayload();

        final Throwable thrown =
                catchThrowable(() -> api.updatePreviousRevisionOfSnippet(value, "encoded_id", "node_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updatePreviousRevisionOfSnippetWithForm_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketSnippet.class, "snippet.json")));

        final BitbucketSnippet result = api().updatePreviousRevisionOfSnippet(
                        "workspace",
                        "encoded_id",
                        "node_id",
                        MultipartFormData.builder().text("field", "value").build());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.snippet());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/snippets/workspace/encoded_id/node_id");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("name=\"field\"");
        });
    }

    @Test
    void updatePreviousRevisionOfSnippetWithForm_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updatePreviousRevisionOfSnippet(
                        "workspace",
                        "encoded_id",
                        "node_id",
                        MultipartFormData.builder().text("field", "value").build()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updatePreviousRevisionOfSnippetWithForm_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketSnippetsApi api = api();
        final MultipartFormData form =
                MultipartFormData.builder().text("field", "value").build();

        final Throwable thrown =
                catchThrowable(() -> api.updatePreviousRevisionOfSnippet(value, "encoded_id", "node_id", form));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updatePreviousRevisionOfSnippetWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(BitbucketSnippet.class, "snippet.json")));

        final BitbucketSnippet result = api().updatePreviousRevisionOfSnippet("workspace", "encoded_id", "node_id");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.snippet());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/snippets/workspace/encoded_id/node_id");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updatePreviousRevisionOfSnippetWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().updatePreviousRevisionOfSnippet("workspace", "encoded_id", "node_id"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updatePreviousRevisionOfSnippetWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final BitbucketSnippetsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updatePreviousRevisionOfSnippet(value, "encoded_id", "node_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deletePreviousRevisionOfSnippet_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deletePreviousRevisionOfSnippet("workspace", "encoded_id", "node_id");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("DELETE /2.0/snippets/workspace/encoded_id/node_id");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deletePreviousRevisionOfSnippet_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deletePreviousRevisionOfSnippet("workspace", "encoded_id", "node_id"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deletePreviousRevisionOfSnippet_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSnippetsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deletePreviousRevisionOfSnippet(value, "encoded_id", "node_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getSnippetRawFileAtRevision_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        final long written = api().getSnippetRawFileAtRevision("workspace", "encoded_id", "node_id", "path", out);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).isEqualTo(3L);
            softly.assertThat(out).hasToString("abc");
            softly.assertThat(captured.getValue().headers().get("Accept"))
                    .contains("application/octet-stream, */*;q=0.1");
        });
    }

    @Test
    void getSnippetRawFileAtRevision_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory)
            throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final Path target = directory.resolve("download.bin");

        final Path written = api().getSnippetRawFileAtRevision("workspace", "encoded_id", "node_id", "path", target);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).hasContent("abc");
            softly.assertThat(captured.getValue().headers().get("Accept"))
                    .contains("application/octet-stream, */*;q=0.1");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getSnippetRawFileAtRevision_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSnippetsApi api = api();
        final OutputStream out = OutputStream.nullOutputStream();

        final Throwable thrown =
                catchThrowable(() -> api.getSnippetRawFileAtRevision(value, "encoded_id", "node_id", "path", out));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getSnippetChangesBetweenVersions_shouldReturnTheText_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "echo hi"));

        final String text = api().getSnippetChangesBetweenVersions("workspace", "encoded_id", "revision");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(text).isEqualTo("echo hi");
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/snippets/workspace/encoded_id/revision/diff");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.headers().get("Accept")).contains("text/plain, */*;q=0.1");
        });
    }

    @Test
    void getSnippetChangesBetweenVersions_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final BitbucketSnippetsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getSnippetChangesBetweenVersions("workspace", "encoded_id", "revision", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getSnippetChangesBetweenVersions_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSnippetsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getSnippetChangesBetweenVersions(value, "encoded_id", "revision"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getSnippetPatchBetweenVersions_shouldReturnTheText_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "echo hi"));

        final String text = api().getSnippetPatchBetweenVersions("workspace", "encoded_id", "revision");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(text).isEqualTo("echo hi");
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/snippets/workspace/encoded_id/revision/patch");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.headers().get("Accept")).contains("text/plain, */*;q=0.1");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getSnippetPatchBetweenVersions_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketSnippetsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getSnippetPatchBetweenVersions(value, "encoded_id", "revision"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }
}
