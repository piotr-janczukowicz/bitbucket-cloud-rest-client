package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchrestrictions;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketClient;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketNotFoundException;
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
class BitbucketBranchRestrictionsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<BitbucketBranchRestrictionsApi, R> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            return request.apply(new BitbucketBranchRestrictionsApi(BitbucketCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<BitbucketBranchRestrictionsApi> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            request.accept(new BitbucketBranchRestrictionsApi(BitbucketCaller.of(client)));
        }
    }

    @Test
    void listBranchRestrictions_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedBranchRestrictions page = BitbucketPaginatedBranchRestrictionsBuilder.builder(
                        BranchRestrictionsCatalogFixtures.paginatedBranchRestrictions())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/branch-restrictions",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketBranchRestriction> items =
                call(api -> api.listBranchRestrictions("workspace", "repo_slug").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/branch-restrictions");
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/branch-restrictions", "pagelen", "100");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/branch-restrictions", "kind");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/branch-restrictions", "pattern");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/branch-restrictions");
    }

    @Test
    void listBranchRestrictions_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP)
                + "/2.0/repositories/workspace/repo_slug/branch-restrictions?page=2";
        final BitbucketPaginatedBranchRestrictions last = BitbucketPaginatedBranchRestrictionsBuilder.builder(
                        BranchRestrictionsCatalogFixtures.paginatedBranchRestrictions())
                .next(null)
                .build();
        final BitbucketPaginatedBranchRestrictions first = BitbucketPaginatedBranchRestrictionsBuilder.builder(last)
                .next(next)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/branch-restrictions",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketBranchRestriction> items =
                call(api -> api.listBranchRestrictions("workspace", "repo_slug").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/branch-restrictions", 2);
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/branch-restrictions", "page", "2");
    }

    @Test
    void createBranchRestrictionRule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/branch-restrictions",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketBranchRestriction.class, "branch-restriction.json")));

        final BitbucketBranchRestriction result = call(api -> api.createBranchRestrictionRule(
                "workspace", "repo_slug", BranchRestrictionsCatalogFixtures.createBranchRestrictionRulePayload()));

        assertThat(result).isEqualTo(BranchRestrictionsCatalogFixtures.branchRestriction());
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/branch-restrictions");
        HTTP.verifyBody(
                POST,
                "/2.0/repositories/workspace/repo_slug/branch-restrictions",
                BitbucketApiStubSupport.json(BranchRestrictionsCatalogFixtures.createBranchRestrictionRulePayload()));
        HTTP.verifyHeader(
                POST, "/2.0/repositories/workspace/repo_slug/branch-restrictions", "Content-Type", "application/json");
    }

    @Test
    void createBranchRestrictionRule_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST, "/2.0/repositories/workspace/repo_slug/branch-restrictions", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketBranchRestrictionsApi, Object> request = api -> api.createBranchRestrictionRule(
                "workspace", "repo_slug", BranchRestrictionsCatalogFixtures.createBranchRestrictionRulePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/branch-restrictions");
    }

    @Test
    void getBranchRestrictionRule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/branch-restrictions/group%2Fsub%2Fproject",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketBranchRestriction.class, "branch-restriction.json")));

        final Optional<BitbucketBranchRestriction> result =
                call(api -> api.getBranchRestrictionRule("workspace", "repo_slug", "group/sub/project"));

        assertThat(result).contains(BranchRestrictionsCatalogFixtures.branchRestriction());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/branch-restrictions/group%2Fsub%2Fproject");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/branch-restrictions/group%2Fsub%2Fproject");
    }

    @Test
    void getBranchRestrictionRule_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/branch-restrictions/group%2Fsub%2Fproject",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketBranchRestriction> result =
                call(api -> api.getBranchRestrictionRule("workspace", "repo_slug", "group/sub/project"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/branch-restrictions/group%2Fsub%2Fproject");
    }

    @Test
    void updateBranchRestrictionRule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/branch-restrictions/group%2Fsub%2Fproject",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketBranchRestriction.class, "branch-restriction.json")));

        final BitbucketBranchRestriction result = call(api -> api.updateBranchRestrictionRule(
                "workspace",
                "repo_slug",
                "group/sub/project",
                BranchRestrictionsCatalogFixtures.updateBranchRestrictionRulePayload()));

        assertThat(result).isEqualTo(BranchRestrictionsCatalogFixtures.branchRestriction());
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/branch-restrictions/group%2Fsub%2Fproject");
        HTTP.verifyBody(
                PUT,
                "/2.0/repositories/workspace/repo_slug/branch-restrictions/group%2Fsub%2Fproject",
                BitbucketApiStubSupport.json(BranchRestrictionsCatalogFixtures.updateBranchRestrictionRulePayload()));
        HTTP.verifyHeader(
                PUT,
                "/2.0/repositories/workspace/repo_slug/branch-restrictions/group%2Fsub%2Fproject",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateBranchRestrictionRule_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/branch-restrictions/group%2Fsub%2Fproject",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketBranchRestrictionsApi, Object> request = api -> api.updateBranchRestrictionRule(
                "workspace",
                "repo_slug",
                "group/sub/project",
                BranchRestrictionsCatalogFixtures.updateBranchRestrictionRulePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/branch-restrictions/group%2Fsub%2Fproject");
    }

    @Test
    void deleteBranchRestrictionRule_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/branch-restrictions/group%2Fsub%2Fproject",
                BitbucketApiStubSupport.noContent());

        run(api -> api.deleteBranchRestrictionRule("workspace", "repo_slug", "group/sub/project"));

        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/branch-restrictions/group%2Fsub%2Fproject");
        HTTP.verifyAbsentBody(
                DELETE, "/2.0/repositories/workspace/repo_slug/branch-restrictions/group%2Fsub%2Fproject");
    }

    @Test
    void deleteBranchRestrictionRule_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/branch-restrictions/group%2Fsub%2Fproject",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketBranchRestrictionsApi> request =
                api -> api.deleteBranchRestrictionRule("workspace", "repo_slug", "group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/branch-restrictions/group%2Fsub%2Fproject");
    }
}
