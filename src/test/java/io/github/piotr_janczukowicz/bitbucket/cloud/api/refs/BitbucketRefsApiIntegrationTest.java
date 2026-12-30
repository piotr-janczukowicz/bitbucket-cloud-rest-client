package io.github.piotr_janczukowicz.bitbucket.cloud.api.refs;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketClient;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketNotFoundException;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketBranch;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRef;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketTag;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.bitbucket.test.BitbucketApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class BitbucketRefsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<BitbucketRefsApi, R> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            return request.apply(new BitbucketRefsApi(BitbucketCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<BitbucketRefsApi> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            request.accept(new BitbucketRefsApi(BitbucketCaller.of(client)));
        }
    }

    @Test
    void listRefs_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedRefs page = BitbucketPaginatedRefsBuilder.builder(RefsCatalogFixtures.paginatedRefs())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/refs",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketRef> items =
                call(api -> api.listRefs("workspace", "repo_slug").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/refs");
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/refs", "pagelen", "100");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/refs", "q");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/refs", "sort");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/refs");
    }

    @Test
    void listRefs_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP) + "/2.0/repositories/workspace/repo_slug/refs?page=2";
        final BitbucketPaginatedRefs last = BitbucketPaginatedRefsBuilder.builder(RefsCatalogFixtures.paginatedRefs())
                .next(null)
                .build();
        final BitbucketPaginatedRefs first =
                BitbucketPaginatedRefsBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/refs",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketRef> items =
                call(api -> api.listRefs("workspace", "repo_slug").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/refs", 2);
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/refs", "page", "2");
    }

    @Test
    void listBranches_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedBranches page = BitbucketPaginatedBranchesBuilder.builder(
                        RefsCatalogFixtures.paginatedBranches())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/refs/branches",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketBranch> items =
                call(api -> api.listBranches("workspace", "repo_slug").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/refs/branches");
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/refs/branches", "pagelen", "100");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/refs/branches", "q");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/refs/branches", "sort");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/refs/branches");
    }

    @Test
    void listBranches_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next =
                BitbucketApiStubSupport.baseUrl(HTTP) + "/2.0/repositories/workspace/repo_slug/refs/branches?page=2";
        final BitbucketPaginatedBranches last = BitbucketPaginatedBranchesBuilder.builder(
                        RefsCatalogFixtures.paginatedBranches())
                .next(null)
                .build();
        final BitbucketPaginatedBranches first =
                BitbucketPaginatedBranchesBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/refs/branches",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketBranch> items =
                call(api -> api.listBranches("workspace", "repo_slug").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/refs/branches", 2);
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/refs/branches", "page", "2");
    }

    @Test
    void createBranch_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/refs/branches",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketBranch.class, "branch.json")));

        final BitbucketBranch result =
                call(api -> api.createBranch("workspace", "repo_slug", RefsCatalogFixtures.createBranchPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.branch());
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/refs/branches");
        HTTP.verifyBody(
                POST,
                "/2.0/repositories/workspace/repo_slug/refs/branches",
                BitbucketApiStubSupport.json(RefsCatalogFixtures.createBranchPayload()));
        HTTP.verifyHeader(
                POST, "/2.0/repositories/workspace/repo_slug/refs/branches", "Content-Type", "application/json");
    }

    @Test
    void createBranch_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/2.0/repositories/workspace/repo_slug/refs/branches", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketRefsApi, Object> request =
                api -> api.createBranch("workspace", "repo_slug", RefsCatalogFixtures.createBranchPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/refs/branches");
    }

    @Test
    void getBranch_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/refs/branches/name",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketBranch.class, "branch.json")));

        final Optional<BitbucketBranch> result = call(api -> api.getBranch("workspace", "repo_slug", "name"));

        assertThat(result).contains(CommonCatalogFixtures.branch());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/refs/branches/name");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/refs/branches/name");
    }

    @Test
    void getBranch_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/2.0/repositories/workspace/repo_slug/refs/branches/name", BitbucketApiStubSupport.notFound());

        final Optional<BitbucketBranch> result = call(api -> api.getBranch("workspace", "repo_slug", "name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/refs/branches/name");
    }

    @Test
    void deleteBranch_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/refs/branches/name",
                BitbucketApiStubSupport.noContent());

        run(api -> api.deleteBranch("workspace", "repo_slug", "name"));

        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/refs/branches/name");
        HTTP.verifyAbsentBody(DELETE, "/2.0/repositories/workspace/repo_slug/refs/branches/name");
    }

    @Test
    void deleteBranch_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE, "/2.0/repositories/workspace/repo_slug/refs/branches/name", BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketRefsApi> request = api -> api.deleteBranch("workspace", "repo_slug", "name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/refs/branches/name");
    }

    @Test
    void listTags_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedTags page = BitbucketPaginatedTagsBuilder.builder(RefsCatalogFixtures.paginatedTags())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/refs/tags",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketTag> items =
                call(api -> api.listTags("workspace", "repo_slug").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/refs/tags");
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/refs/tags", "pagelen", "100");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/refs/tags", "q");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/refs/tags", "sort");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/refs/tags");
    }

    @Test
    void listTags_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next =
                BitbucketApiStubSupport.baseUrl(HTTP) + "/2.0/repositories/workspace/repo_slug/refs/tags?page=2";
        final BitbucketPaginatedTags last = BitbucketPaginatedTagsBuilder.builder(RefsCatalogFixtures.paginatedTags())
                .next(null)
                .build();
        final BitbucketPaginatedTags first =
                BitbucketPaginatedTagsBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/refs/tags",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketTag> items =
                call(api -> api.listTags("workspace", "repo_slug").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/refs/tags", 2);
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/refs/tags", "page", "2");
    }

    @Test
    void createTag_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/refs/tags",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketTag.class, "tag.json")));

        final BitbucketTag result =
                call(api -> api.createTag("workspace", "repo_slug", RefsCatalogFixtures.createTagPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.tag());
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/refs/tags");
        HTTP.verifyBody(
                POST,
                "/2.0/repositories/workspace/repo_slug/refs/tags",
                BitbucketApiStubSupport.json(RefsCatalogFixtures.createTagPayload()));
        HTTP.verifyHeader(POST, "/2.0/repositories/workspace/repo_slug/refs/tags", "Content-Type", "application/json");
    }

    @Test
    void createTag_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/2.0/repositories/workspace/repo_slug/refs/tags", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketRefsApi, Object> request =
                api -> api.createTag("workspace", "repo_slug", RefsCatalogFixtures.createTagPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/refs/tags");
    }

    @Test
    void getTag_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/refs/tags/name",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketTag.class, "tag.json")));

        final Optional<BitbucketTag> result = call(api -> api.getTag("workspace", "repo_slug", "name"));

        assertThat(result).contains(CommonCatalogFixtures.tag());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/refs/tags/name");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/refs/tags/name");
    }

    @Test
    void getTag_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/2.0/repositories/workspace/repo_slug/refs/tags/name", BitbucketApiStubSupport.notFound());

        final Optional<BitbucketTag> result = call(api -> api.getTag("workspace", "repo_slug", "name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/refs/tags/name");
    }

    @Test
    void deleteTag_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/2.0/repositories/workspace/repo_slug/refs/tags/name", BitbucketApiStubSupport.noContent());

        run(api -> api.deleteTag("workspace", "repo_slug", "name"));

        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/refs/tags/name");
        HTTP.verifyAbsentBody(DELETE, "/2.0/repositories/workspace/repo_slug/refs/tags/name");
    }

    @Test
    void deleteTag_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/2.0/repositories/workspace/repo_slug/refs/tags/name", BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketRefsApi> request = api -> api.deleteTag("workspace", "repo_slug", "name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/refs/tags/name");
    }
}
