package io.github.piotr_janczukowicz.bitbucket.cloud.api.snippets;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketClient;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketNotFoundException;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedAccounts;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedAccountsBuilder;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippet;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippetComment;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippetCommit;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.bitbucket.test.BitbucketApiStubSupport;
import io.github.piotr_janczukowicz.http.MultipartFormData;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URI;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.io.TempDir;

@IntegrationTest
class BitbucketSnippetsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<BitbucketSnippetsApi, R> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            return request.apply(new BitbucketSnippetsApi(BitbucketCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<BitbucketSnippetsApi> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            request.accept(new BitbucketSnippetsApi(BitbucketCaller.of(client)));
        }
    }

    @Test
    void createSnippet_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/snippets",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketSnippet.class, "snippet.json")));

        final BitbucketSnippet result = call(api -> api.createSnippet(SnippetsCatalogFixtures.createSnippetPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.snippet());
        HTTP.verifyRequested(POST, "/2.0/snippets");
        HTTP.verifyBody(
                POST, "/2.0/snippets", BitbucketApiStubSupport.json(SnippetsCatalogFixtures.createSnippetPayload()));
        HTTP.verifyHeader(POST, "/2.0/snippets", "Content-Type", "application/json");
    }

    @Test
    void createSnippet_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/2.0/snippets", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketSnippetsApi, Object> request =
                api -> api.createSnippet(SnippetsCatalogFixtures.createSnippetPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/snippets");
    }

    @Test
    void createSnippetWithForm_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/snippets",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketSnippet.class, "snippet.json")));

        final BitbucketSnippet result = call(api -> api.createSnippet(
                MultipartFormData.builder().text("field", "value").build()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.snippet());
        HTTP.verifyRequested(POST, "/2.0/snippets");
    }

    @Test
    void createSnippetWithForm_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/2.0/snippets", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketSnippetsApi, Object> request = api -> api.createSnippet(
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/snippets");
    }

    @Test
    void listSnippetsInWorkspace_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedSnippets page = BitbucketPaginatedSnippetsBuilder.builder(
                        SnippetsCatalogFixtures.paginatedSnippets())
                .next(null)
                .build();
        HTTP.stub(GET, "/2.0/snippets/workspace", BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketSnippet> items =
                call(api -> api.listSnippetsInWorkspace("workspace").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/snippets/workspace");
        HTTP.verifyQueryParam(GET, "/2.0/snippets/workspace", "pagelen", "100");
        HTTP.verifyNoQueryParam(GET, "/2.0/snippets/workspace", "role");
        HTTP.verifyAbsentBody(GET, "/2.0/snippets/workspace");
    }

    @Test
    void listSnippetsInWorkspace_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP) + "/2.0/snippets/workspace?page=2";
        final BitbucketPaginatedSnippets last = BitbucketPaginatedSnippetsBuilder.builder(
                        SnippetsCatalogFixtures.paginatedSnippets())
                .next(null)
                .build();
        final BitbucketPaginatedSnippets first =
                BitbucketPaginatedSnippetsBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/snippets/workspace",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketSnippet> items =
                call(api -> api.listSnippetsInWorkspace("workspace").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/snippets/workspace", 2);
        HTTP.verifyQueryParam(GET, "/2.0/snippets/workspace", "page", "2");
    }

    @Test
    void createSnippetForWorkspace_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/snippets/workspace",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketSnippet.class, "snippet.json")));

        final BitbucketSnippet result = call(api ->
                api.createSnippetForWorkspace("workspace", SnippetsCatalogFixtures.createSnippetForWorkspacePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.snippet());
        HTTP.verifyRequested(POST, "/2.0/snippets/workspace");
        HTTP.verifyBody(
                POST,
                "/2.0/snippets/workspace",
                BitbucketApiStubSupport.json(SnippetsCatalogFixtures.createSnippetForWorkspacePayload()));
        HTTP.verifyHeader(POST, "/2.0/snippets/workspace", "Content-Type", "application/json");
    }

    @Test
    void createSnippetForWorkspace_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/2.0/snippets/workspace", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketSnippetsApi, Object> request = api ->
                api.createSnippetForWorkspace("workspace", SnippetsCatalogFixtures.createSnippetForWorkspacePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/snippets/workspace");
    }

    @Test
    void createSnippetForWorkspaceWithForm_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/snippets/workspace",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketSnippet.class, "snippet.json")));

        final BitbucketSnippet result = call(api -> api.createSnippetForWorkspace(
                "workspace", MultipartFormData.builder().text("field", "value").build()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.snippet());
        HTTP.verifyRequested(POST, "/2.0/snippets/workspace");
    }

    @Test
    void createSnippetForWorkspaceWithForm_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/2.0/snippets/workspace", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketSnippetsApi, Object> request = api -> api.createSnippetForWorkspace(
                "workspace", MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/snippets/workspace");
    }

    @Test
    void getSnippet_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/snippets/workspace/encoded_id",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketSnippet.class, "snippet.json")));

        final Optional<BitbucketSnippet> result = call(api -> api.getSnippet("workspace", "encoded_id"));

        assertThat(result).contains(CommonCatalogFixtures.snippet());
        HTTP.verifyRequested(GET, "/2.0/snippets/workspace/encoded_id");
        HTTP.verifyAbsentBody(GET, "/2.0/snippets/workspace/encoded_id");
    }

    @Test
    void getSnippet_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/2.0/snippets/workspace/encoded_id", BitbucketApiStubSupport.notFound());

        final Optional<BitbucketSnippet> result = call(api -> api.getSnippet("workspace", "encoded_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/snippets/workspace/encoded_id");
    }

    @Test
    void updateSnippet_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/snippets/workspace/encoded_id",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketSnippet.class, "snippet.json")));

        final BitbucketSnippet result = call(
                api -> api.updateSnippet("workspace", "encoded_id", SnippetsCatalogFixtures.updateSnippetPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.snippet());
        HTTP.verifyRequested(PUT, "/2.0/snippets/workspace/encoded_id");
        HTTP.verifyBody(
                PUT,
                "/2.0/snippets/workspace/encoded_id",
                BitbucketApiStubSupport.json(SnippetsCatalogFixtures.updateSnippetPayload()));
        HTTP.verifyHeader(PUT, "/2.0/snippets/workspace/encoded_id", "Content-Type", "application/json");
    }

    @Test
    void updateSnippet_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/2.0/snippets/workspace/encoded_id", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketSnippetsApi, Object> request =
                api -> api.updateSnippet("workspace", "encoded_id", SnippetsCatalogFixtures.updateSnippetPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/snippets/workspace/encoded_id");
    }

    @Test
    void updateSnippetWithForm_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/snippets/workspace/encoded_id",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketSnippet.class, "snippet.json")));

        final BitbucketSnippet result = call(api -> api.updateSnippet(
                "workspace",
                "encoded_id",
                MultipartFormData.builder().text("field", "value").build()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.snippet());
        HTTP.verifyRequested(PUT, "/2.0/snippets/workspace/encoded_id");
    }

    @Test
    void updateSnippetWithForm_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/2.0/snippets/workspace/encoded_id", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketSnippetsApi, Object> request = api -> api.updateSnippet(
                "workspace",
                "encoded_id",
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/snippets/workspace/encoded_id");
    }

    @Test
    void updateSnippetWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/snippets/workspace/encoded_id",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketSnippet.class, "snippet.json")));

        final BitbucketSnippet result = call(api -> api.updateSnippet("workspace", "encoded_id"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.snippet());
        HTTP.verifyRequested(PUT, "/2.0/snippets/workspace/encoded_id");
        HTTP.verifyAbsentBody(PUT, "/2.0/snippets/workspace/encoded_id");
    }

    @Test
    void updateSnippetWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/2.0/snippets/workspace/encoded_id", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketSnippetsApi, Object> request = api -> api.updateSnippet("workspace", "encoded_id");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/snippets/workspace/encoded_id");
    }

    @Test
    void deleteSnippet_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/2.0/snippets/workspace/encoded_id", BitbucketApiStubSupport.noContent());

        run(api -> api.deleteSnippet("workspace", "encoded_id"));

        HTTP.verifyRequested(DELETE, "/2.0/snippets/workspace/encoded_id");
        HTTP.verifyAbsentBody(DELETE, "/2.0/snippets/workspace/encoded_id");
    }

    @Test
    void deleteSnippet_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/2.0/snippets/workspace/encoded_id", BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketSnippetsApi> request = api -> api.deleteSnippet("workspace", "encoded_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/snippets/workspace/encoded_id");
    }

    @Test
    void listSnippetComments_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedSnippetComments page = BitbucketPaginatedSnippetCommentsBuilder.builder(
                        SnippetsCatalogFixtures.paginatedSnippetComments())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/snippets/workspace/encoded_id/comments",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketSnippetComment> items =
                call(api -> api.listSnippetComments("workspace", "encoded_id").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/snippets/workspace/encoded_id/comments");
        HTTP.verifyQueryParam(GET, "/2.0/snippets/workspace/encoded_id/comments", "pagelen", "100");
        HTTP.verifyNoQueryParam(GET, "/2.0/snippets/workspace/encoded_id/comments", "sort");
        HTTP.verifyAbsentBody(GET, "/2.0/snippets/workspace/encoded_id/comments");
    }

    @Test
    void listSnippetComments_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next =
                BitbucketApiStubSupport.baseUrl(HTTP) + "/2.0/snippets/workspace/encoded_id/comments?page=2";
        final BitbucketPaginatedSnippetComments last = BitbucketPaginatedSnippetCommentsBuilder.builder(
                        SnippetsCatalogFixtures.paginatedSnippetComments())
                .next(null)
                .build();
        final BitbucketPaginatedSnippetComments first = BitbucketPaginatedSnippetCommentsBuilder.builder(last)
                .next(next)
                .build();
        HTTP.stub(
                GET,
                "/2.0/snippets/workspace/encoded_id/comments",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketSnippetComment> items =
                call(api -> api.listSnippetComments("workspace", "encoded_id").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/snippets/workspace/encoded_id/comments", 2);
        HTTP.verifyQueryParam(GET, "/2.0/snippets/workspace/encoded_id/comments", "page", "2");
    }

    @Test
    void createSnippetComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/snippets/workspace/encoded_id/comments",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketSnippetComment.class, "snippet-comment.json")));

        final BitbucketSnippetComment result = call(api -> api.createSnippetComment(
                "workspace", "encoded_id", SnippetsCatalogFixtures.createSnippetCommentPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.snippetComment());
        HTTP.verifyRequested(POST, "/2.0/snippets/workspace/encoded_id/comments");
        HTTP.verifyBody(
                POST,
                "/2.0/snippets/workspace/encoded_id/comments",
                BitbucketApiStubSupport.json(SnippetsCatalogFixtures.createSnippetCommentPayload()));
        HTTP.verifyHeader(POST, "/2.0/snippets/workspace/encoded_id/comments", "Content-Type", "application/json");
    }

    @Test
    void createSnippetComment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/2.0/snippets/workspace/encoded_id/comments", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketSnippetsApi, Object> request = api -> api.createSnippetComment(
                "workspace", "encoded_id", SnippetsCatalogFixtures.createSnippetCommentPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/snippets/workspace/encoded_id/comments");
    }

    @Test
    void getSnippetComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/snippets/workspace/encoded_id/comments/3000000000",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketSnippetComment.class, "snippet-comment.json")));

        final Optional<BitbucketSnippetComment> result =
                call(api -> api.getSnippetComment("workspace", "encoded_id", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.snippetComment());
        HTTP.verifyRequested(GET, "/2.0/snippets/workspace/encoded_id/comments/3000000000");
        HTTP.verifyAbsentBody(GET, "/2.0/snippets/workspace/encoded_id/comments/3000000000");
    }

    @Test
    void getSnippetComment_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/2.0/snippets/workspace/encoded_id/comments/3000000000", BitbucketApiStubSupport.notFound());

        final Optional<BitbucketSnippetComment> result =
                call(api -> api.getSnippetComment("workspace", "encoded_id", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/snippets/workspace/encoded_id/comments/3000000000");
    }

    @Test
    void updateSnippetComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/snippets/workspace/encoded_id/comments/3000000000",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketSnippetComment.class, "snippet-comment.json")));

        final BitbucketSnippetComment result = call(api -> api.updateSnippetComment(
                "workspace", "encoded_id", 3_000_000_000L, SnippetsCatalogFixtures.updateSnippetCommentPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.snippetComment());
        HTTP.verifyRequested(PUT, "/2.0/snippets/workspace/encoded_id/comments/3000000000");
        HTTP.verifyBody(
                PUT,
                "/2.0/snippets/workspace/encoded_id/comments/3000000000",
                BitbucketApiStubSupport.json(SnippetsCatalogFixtures.updateSnippetCommentPayload()));
        HTTP.verifyHeader(
                PUT, "/2.0/snippets/workspace/encoded_id/comments/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateSnippetComment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/2.0/snippets/workspace/encoded_id/comments/3000000000", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketSnippetsApi, Object> request = api -> api.updateSnippetComment(
                "workspace", "encoded_id", 3_000_000_000L, SnippetsCatalogFixtures.updateSnippetCommentPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/snippets/workspace/encoded_id/comments/3000000000");
    }

    @Test
    void deleteSnippetComment_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE, "/2.0/snippets/workspace/encoded_id/comments/3000000000", BitbucketApiStubSupport.noContent());

        run(api -> api.deleteSnippetComment("workspace", "encoded_id", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/2.0/snippets/workspace/encoded_id/comments/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/2.0/snippets/workspace/encoded_id/comments/3000000000");
    }

    @Test
    void deleteSnippetComment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/2.0/snippets/workspace/encoded_id/comments/3000000000", BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketSnippetsApi> request =
                api -> api.deleteSnippetComment("workspace", "encoded_id", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/snippets/workspace/encoded_id/comments/3000000000");
    }

    @Test
    void listSnippetChanges_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedSnippetCommits page = BitbucketPaginatedSnippetCommitsBuilder.builder(
                        SnippetsCatalogFixtures.paginatedSnippetCommits())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/snippets/workspace/encoded_id/commits",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketSnippetCommit> items =
                call(api -> api.listSnippetChanges("workspace", "encoded_id").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/snippets/workspace/encoded_id/commits");
        HTTP.verifyQueryParam(GET, "/2.0/snippets/workspace/encoded_id/commits", "pagelen", "100");
        HTTP.verifyAbsentBody(GET, "/2.0/snippets/workspace/encoded_id/commits");
    }

    @Test
    void listSnippetChanges_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP) + "/2.0/snippets/workspace/encoded_id/commits?page=2";
        final BitbucketPaginatedSnippetCommits last = BitbucketPaginatedSnippetCommitsBuilder.builder(
                        SnippetsCatalogFixtures.paginatedSnippetCommits())
                .next(null)
                .build();
        final BitbucketPaginatedSnippetCommits first =
                BitbucketPaginatedSnippetCommitsBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/snippets/workspace/encoded_id/commits",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketSnippetCommit> items =
                call(api -> api.listSnippetChanges("workspace", "encoded_id").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/snippets/workspace/encoded_id/commits", 2);
        HTTP.verifyQueryParam(GET, "/2.0/snippets/workspace/encoded_id/commits", "page", "2");
    }

    @Test
    void getPreviousSnippetChange_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/snippets/workspace/encoded_id/commits/revision",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketSnippetCommit.class, "snippet-commit.json")));

        final Optional<BitbucketSnippetCommit> result =
                call(api -> api.getPreviousSnippetChange("workspace", "encoded_id", "revision"));

        assertThat(result).contains(CommonCatalogFixtures.snippetCommit());
        HTTP.verifyRequested(GET, "/2.0/snippets/workspace/encoded_id/commits/revision");
        HTTP.verifyAbsentBody(GET, "/2.0/snippets/workspace/encoded_id/commits/revision");
    }

    @Test
    void getPreviousSnippetChange_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/2.0/snippets/workspace/encoded_id/commits/revision", BitbucketApiStubSupport.notFound());

        final Optional<BitbucketSnippetCommit> result =
                call(api -> api.getPreviousSnippetChange("workspace", "encoded_id", "revision"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/snippets/workspace/encoded_id/commits/revision");
    }

    @Test
    void getSnippetRawFileAtHead_shouldReturnTheLocation_whenResponseIsARedirect() throws Exception {
        HTTP.stubRedirect(
                "/2.0/snippets/workspace/encoded_id/files/path", "https://bitbucket.example.test/files/1", 302);

        final URI location = call(api -> api.getSnippetRawFileAtHead("workspace", "encoded_id", "path"));

        assertThat(location).hasToString("https://bitbucket.example.test/files/1");
    }

    @Test
    void getSnippetRawFileAtHead_shouldWriteTheBytes_whenTheRedirectLeadsToAFile() throws Exception {
        HTTP.stubRedirect(
                "/2.0/snippets/workspace/encoded_id/files/path",
                HTTP.uri("/redirected.bin").toString(),
                302);
        HTTP.stub(GET, "/redirected.bin", StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.getSnippetRawFileAtHead("workspace", "encoded_id", "path", out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/redirected.bin");
        HTTP.verifyHeader(GET, "/redirected.bin", "Accept", "*/*");
    }

    @Test
    void isWatchingSnippet_shouldReturnTrue_whenTheResourceExists() throws Exception {
        HTTP.stub(GET, "/2.0/snippets/workspace/encoded_id/watch", 200);

        final boolean exists = call(api -> api.isWatchingSnippet("workspace", "encoded_id"));

        assertThat(exists).isTrue();
    }

    @Test
    void watchSnippet_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/2.0/snippets/workspace/encoded_id/watch", BitbucketApiStubSupport.noContent());

        run(api -> api.watchSnippet("workspace", "encoded_id"));

        HTTP.verifyRequested(PUT, "/2.0/snippets/workspace/encoded_id/watch");
        HTTP.verifyAbsentBody(PUT, "/2.0/snippets/workspace/encoded_id/watch");
    }

    @Test
    void watchSnippet_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/2.0/snippets/workspace/encoded_id/watch", BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketSnippetsApi> request = api -> api.watchSnippet("workspace", "encoded_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/snippets/workspace/encoded_id/watch");
    }

    @Test
    void stopWatchingSnippet_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/2.0/snippets/workspace/encoded_id/watch", BitbucketApiStubSupport.noContent());

        run(api -> api.stopWatchingSnippet("workspace", "encoded_id"));

        HTTP.verifyRequested(DELETE, "/2.0/snippets/workspace/encoded_id/watch");
        HTTP.verifyAbsentBody(DELETE, "/2.0/snippets/workspace/encoded_id/watch");
    }

    @Test
    void stopWatchingSnippet_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/2.0/snippets/workspace/encoded_id/watch", BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketSnippetsApi> request = api -> api.stopWatchingSnippet("workspace", "encoded_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/snippets/workspace/encoded_id/watch");
    }

    @Test
    void listUsersWatchingSnippet_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedAccounts page = BitbucketPaginatedAccountsBuilder.builder(
                        CommonCatalogFixtures.paginatedAccounts())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/snippets/workspace/encoded_id/watchers",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketAccount> items = call(
                api -> api.listUsersWatchingSnippet("workspace", "encoded_id").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/snippets/workspace/encoded_id/watchers");
        HTTP.verifyQueryParam(GET, "/2.0/snippets/workspace/encoded_id/watchers", "pagelen", "100");
        HTTP.verifyAbsentBody(GET, "/2.0/snippets/workspace/encoded_id/watchers");
    }

    @Test
    void listUsersWatchingSnippet_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next =
                BitbucketApiStubSupport.baseUrl(HTTP) + "/2.0/snippets/workspace/encoded_id/watchers?page=2";
        final BitbucketPaginatedAccounts last = BitbucketPaginatedAccountsBuilder.builder(
                        CommonCatalogFixtures.paginatedAccounts())
                .next(null)
                .build();
        final BitbucketPaginatedAccounts first =
                BitbucketPaginatedAccountsBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/snippets/workspace/encoded_id/watchers",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketAccount> items = call(
                api -> api.listUsersWatchingSnippet("workspace", "encoded_id").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/snippets/workspace/encoded_id/watchers", 2);
        HTTP.verifyQueryParam(GET, "/2.0/snippets/workspace/encoded_id/watchers", "page", "2");
    }

    @Test
    void getPreviousRevisionOfSnippet_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/snippets/workspace/encoded_id/node_id",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketSnippet.class, "snippet.json")));

        final Optional<BitbucketSnippet> result =
                call(api -> api.getPreviousRevisionOfSnippet("workspace", "encoded_id", "node_id"));

        assertThat(result).contains(CommonCatalogFixtures.snippet());
        HTTP.verifyRequested(GET, "/2.0/snippets/workspace/encoded_id/node_id");
        HTTP.verifyAbsentBody(GET, "/2.0/snippets/workspace/encoded_id/node_id");
    }

    @Test
    void getPreviousRevisionOfSnippet_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/2.0/snippets/workspace/encoded_id/node_id", BitbucketApiStubSupport.notFound());

        final Optional<BitbucketSnippet> result =
                call(api -> api.getPreviousRevisionOfSnippet("workspace", "encoded_id", "node_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/snippets/workspace/encoded_id/node_id");
    }

    @Test
    void updatePreviousRevisionOfSnippet_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/snippets/workspace/encoded_id/node_id",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketSnippet.class, "snippet.json")));

        final BitbucketSnippet result = call(api -> api.updatePreviousRevisionOfSnippet(
                "workspace",
                "encoded_id",
                "node_id",
                SnippetsCatalogFixtures.updatePreviousRevisionOfSnippetPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.snippet());
        HTTP.verifyRequested(PUT, "/2.0/snippets/workspace/encoded_id/node_id");
        HTTP.verifyBody(
                PUT,
                "/2.0/snippets/workspace/encoded_id/node_id",
                BitbucketApiStubSupport.json(SnippetsCatalogFixtures.updatePreviousRevisionOfSnippetPayload()));
        HTTP.verifyHeader(PUT, "/2.0/snippets/workspace/encoded_id/node_id", "Content-Type", "application/json");
    }

    @Test
    void updatePreviousRevisionOfSnippet_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/2.0/snippets/workspace/encoded_id/node_id", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketSnippetsApi, Object> request = api -> api.updatePreviousRevisionOfSnippet(
                "workspace", "encoded_id", "node_id", SnippetsCatalogFixtures.updatePreviousRevisionOfSnippetPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/snippets/workspace/encoded_id/node_id");
    }

    @Test
    void updatePreviousRevisionOfSnippetWithForm_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/snippets/workspace/encoded_id/node_id",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketSnippet.class, "snippet.json")));

        final BitbucketSnippet result = call(api -> api.updatePreviousRevisionOfSnippet(
                "workspace",
                "encoded_id",
                "node_id",
                MultipartFormData.builder().text("field", "value").build()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.snippet());
        HTTP.verifyRequested(PUT, "/2.0/snippets/workspace/encoded_id/node_id");
    }

    @Test
    void updatePreviousRevisionOfSnippetWithForm_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/2.0/snippets/workspace/encoded_id/node_id", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketSnippetsApi, Object> request = api -> api.updatePreviousRevisionOfSnippet(
                "workspace",
                "encoded_id",
                "node_id",
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/snippets/workspace/encoded_id/node_id");
    }

    @Test
    void updatePreviousRevisionOfSnippetWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/snippets/workspace/encoded_id/node_id",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketSnippet.class, "snippet.json")));

        final BitbucketSnippet result =
                call(api -> api.updatePreviousRevisionOfSnippet("workspace", "encoded_id", "node_id"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.snippet());
        HTTP.verifyRequested(PUT, "/2.0/snippets/workspace/encoded_id/node_id");
        HTTP.verifyAbsentBody(PUT, "/2.0/snippets/workspace/encoded_id/node_id");
    }

    @Test
    void updatePreviousRevisionOfSnippetWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/2.0/snippets/workspace/encoded_id/node_id", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketSnippetsApi, Object> request =
                api -> api.updatePreviousRevisionOfSnippet("workspace", "encoded_id", "node_id");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/snippets/workspace/encoded_id/node_id");
    }

    @Test
    void deletePreviousRevisionOfSnippet_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/2.0/snippets/workspace/encoded_id/node_id", BitbucketApiStubSupport.noContent());

        run(api -> api.deletePreviousRevisionOfSnippet("workspace", "encoded_id", "node_id"));

        HTTP.verifyRequested(DELETE, "/2.0/snippets/workspace/encoded_id/node_id");
        HTTP.verifyAbsentBody(DELETE, "/2.0/snippets/workspace/encoded_id/node_id");
    }

    @Test
    void deletePreviousRevisionOfSnippet_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/2.0/snippets/workspace/encoded_id/node_id", BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketSnippetsApi> request =
                api -> api.deletePreviousRevisionOfSnippet("workspace", "encoded_id", "node_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/snippets/workspace/encoded_id/node_id");
    }

    @Test
    void getSnippetRawFileAtRevision_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/snippets/workspace/encoded_id/node_id/files/path",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.getSnippetRawFileAtRevision("workspace", "encoded_id", "node_id", "path", out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/2.0/snippets/workspace/encoded_id/node_id/files/path");
        HTTP.verifyAbsentBody(GET, "/2.0/snippets/workspace/encoded_id/node_id/files/path");
        HTTP.verifyHeader(
                GET,
                "/2.0/snippets/workspace/encoded_id/node_id/files/path",
                "Accept",
                "application/octet-stream, */*;q=0.1");
    }

    @Test
    void getSnippetRawFileAtRevision_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory)
            throws Exception {
        HTTP.stub(
                GET,
                "/2.0/snippets/workspace/encoded_id/node_id/files/path",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final Path target = directory.resolve("download.bin");

        final Path written =
                call(api -> api.getSnippetRawFileAtRevision("workspace", "encoded_id", "node_id", "path", target));

        assertThat(written).hasBinaryContent(new byte[] {1, 2, 3});
    }

    @Test
    void getSnippetChangesBetweenVersions_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(GET, "/2.0/snippets/workspace/encoded_id/revision/diff", BitbucketApiStubSupport.okJson("echo hi"));

        final String text = call(api -> api.getSnippetChangesBetweenVersions("workspace", "encoded_id", "revision"));

        assertThat(text).isEqualTo("echo hi");
        HTTP.verifyRequested(GET, "/2.0/snippets/workspace/encoded_id/revision/diff");
        HTTP.verifyNoQueryParam(GET, "/2.0/snippets/workspace/encoded_id/revision/diff", "path");
        HTTP.verifyAbsentBody(GET, "/2.0/snippets/workspace/encoded_id/revision/diff");
        HTTP.verifyHeader(GET, "/2.0/snippets/workspace/encoded_id/revision/diff", "Accept", "text/plain, */*;q=0.1");
    }

    @Test
    void getSnippetPatchBetweenVersions_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(GET, "/2.0/snippets/workspace/encoded_id/revision/patch", BitbucketApiStubSupport.okJson("echo hi"));

        final String text = call(api -> api.getSnippetPatchBetweenVersions("workspace", "encoded_id", "revision"));

        assertThat(text).isEqualTo("echo hi");
        HTTP.verifyRequested(GET, "/2.0/snippets/workspace/encoded_id/revision/patch");
        HTTP.verifyAbsentBody(GET, "/2.0/snippets/workspace/encoded_id/revision/patch");
        HTTP.verifyHeader(GET, "/2.0/snippets/workspace/encoded_id/revision/patch", "Accept", "text/plain, */*;q=0.1");
    }
}
