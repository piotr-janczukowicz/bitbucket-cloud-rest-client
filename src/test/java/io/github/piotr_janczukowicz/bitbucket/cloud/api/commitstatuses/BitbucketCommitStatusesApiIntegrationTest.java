package io.github.piotr_janczukowicz.bitbucket.cloud.api.commitstatuses;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketClient;
import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketNotFoundException;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommitStatus;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedCommitStatuses;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedCommitStatusesBuilder;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.bitbucket.test.BitbucketApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class BitbucketCommitStatusesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<BitbucketCommitStatusesApi, R> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            return request.apply(new BitbucketCommitStatusesApi(BitbucketCaller.of(client)));
        }
    }

    @Test
    void listCommitStatusesForCommit_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedCommitStatuses page = BitbucketPaginatedCommitStatusesBuilder.builder(
                        CommonCatalogFixtures.paginatedCommitStatuses())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/commit/commit/statuses",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketCommitStatus> items =
                call(api -> api.listCommitStatusesForCommit("workspace", "repo_slug", "commit")
                        .all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/commit/commit/statuses");
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/commit/commit/statuses", "pagelen", "100");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/commit/commit/statuses", "refname");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/commit/commit/statuses", "q");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/commit/commit/statuses", "sort");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/commit/commit/statuses");
    }

    @Test
    void listCommitStatusesForCommit_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP)
                + "/2.0/repositories/workspace/repo_slug/commit/commit/statuses?page=2";
        final BitbucketPaginatedCommitStatuses last = BitbucketPaginatedCommitStatusesBuilder.builder(
                        CommonCatalogFixtures.paginatedCommitStatuses())
                .next(null)
                .build();
        final BitbucketPaginatedCommitStatuses first =
                BitbucketPaginatedCommitStatusesBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/commit/commit/statuses",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketCommitStatus> items =
                call(api -> api.listCommitStatusesForCommit("workspace", "repo_slug", "commit")
                        .all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/commit/commit/statuses", 2);
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/commit/commit/statuses", "page", "2");
    }

    @Test
    void createBuildStatusForCommit_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/commit/commit/statuses/build",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketCommitStatus.class, "commit-status.json")));

        final BitbucketCommitStatus result = call(api -> api.createBuildStatusForCommit(
                "workspace", "repo_slug", "commit", CommitStatusesCatalogFixtures.createBuildStatusForCommitPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.commitStatus());
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/commit/commit/statuses/build");
        HTTP.verifyBody(
                POST,
                "/2.0/repositories/workspace/repo_slug/commit/commit/statuses/build",
                BitbucketApiStubSupport.json(CommitStatusesCatalogFixtures.createBuildStatusForCommitPayload()));
        HTTP.verifyHeader(
                POST,
                "/2.0/repositories/workspace/repo_slug/commit/commit/statuses/build",
                "Content-Type",
                "application/json");
    }

    @Test
    void createBuildStatusForCommit_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/commit/commit/statuses/build",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketCommitStatusesApi, Object> request = api -> api.createBuildStatusForCommit(
                "workspace", "repo_slug", "commit", CommitStatusesCatalogFixtures.createBuildStatusForCommitPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/commit/commit/statuses/build");
    }

    @Test
    void createBuildStatusForCommitWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/commit/commit/statuses/build",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketCommitStatus.class, "commit-status.json")));

        final BitbucketCommitStatus result =
                call(api -> api.createBuildStatusForCommit("workspace", "repo_slug", "commit"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.commitStatus());
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/commit/commit/statuses/build");
        HTTP.verifyAbsentBody(POST, "/2.0/repositories/workspace/repo_slug/commit/commit/statuses/build");
    }

    @Test
    void createBuildStatusForCommitWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/commit/commit/statuses/build",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketCommitStatusesApi, Object> request =
                api -> api.createBuildStatusForCommit("workspace", "repo_slug", "commit");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/commit/commit/statuses/build");
    }

    @Test
    void getBuildStatusForCommit_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/commit/commit/statuses/build/key",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketCommitStatus.class, "commit-status.json")));

        final Optional<BitbucketCommitStatus> result =
                call(api -> api.getBuildStatusForCommit("workspace", "repo_slug", "commit", "key"));

        assertThat(result).contains(CommonCatalogFixtures.commitStatus());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/commit/commit/statuses/build/key");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/commit/commit/statuses/build/key");
    }

    @Test
    void getBuildStatusForCommit_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/commit/commit/statuses/build/key",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketCommitStatus> result =
                call(api -> api.getBuildStatusForCommit("workspace", "repo_slug", "commit", "key"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/commit/commit/statuses/build/key");
    }

    @Test
    void updateBuildStatusForCommit_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/commit/commit/statuses/build/key",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketCommitStatus.class, "commit-status.json")));

        final BitbucketCommitStatus result = call(api -> api.updateBuildStatusForCommit(
                "workspace",
                "repo_slug",
                "commit",
                "key",
                CommitStatusesCatalogFixtures.updateBuildStatusForCommitPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.commitStatus());
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/commit/commit/statuses/build/key");
        HTTP.verifyBody(
                PUT,
                "/2.0/repositories/workspace/repo_slug/commit/commit/statuses/build/key",
                BitbucketApiStubSupport.json(CommitStatusesCatalogFixtures.updateBuildStatusForCommitPayload()));
        HTTP.verifyHeader(
                PUT,
                "/2.0/repositories/workspace/repo_slug/commit/commit/statuses/build/key",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateBuildStatusForCommit_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/commit/commit/statuses/build/key",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketCommitStatusesApi, Object> request = api -> api.updateBuildStatusForCommit(
                "workspace",
                "repo_slug",
                "commit",
                "key",
                CommitStatusesCatalogFixtures.updateBuildStatusForCommitPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/commit/commit/statuses/build/key");
    }

    @Test
    void updateBuildStatusForCommitWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/commit/commit/statuses/build/key",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketCommitStatus.class, "commit-status.json")));

        final BitbucketCommitStatus result =
                call(api -> api.updateBuildStatusForCommit("workspace", "repo_slug", "commit", "key"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.commitStatus());
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/commit/commit/statuses/build/key");
        HTTP.verifyAbsentBody(PUT, "/2.0/repositories/workspace/repo_slug/commit/commit/statuses/build/key");
    }

    @Test
    void updateBuildStatusForCommitWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/commit/commit/statuses/build/key",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketCommitStatusesApi, Object> request =
                api -> api.updateBuildStatusForCommit("workspace", "repo_slug", "commit", "key");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/commit/commit/statuses/build/key");
    }
}
