package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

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
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedRepositoryPermissions;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedRepositoryPermissionsBuilder;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedWebhookSubscriptions;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPaginatedWebhookSubscriptionsBuilder;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRepository;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRepositoryPermission;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketWebhookSubscription;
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
class BitbucketRepositoriesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<BitbucketRepositoriesApi, R> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            return request.apply(new BitbucketRepositoriesApi(BitbucketCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<BitbucketRepositoriesApi> request) throws IOException {
        try (BitbucketClient client = BitbucketApiStubSupport.client(HTTP)) {
            request.accept(new BitbucketRepositoriesApi(BitbucketCaller.of(client)));
        }
    }

    @Test
    void listRepositoriesInWorkspace_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedRepositories page = BitbucketPaginatedRepositoriesBuilder.builder(
                        RepositoriesCatalogFixtures.paginatedRepositories())
                .next(null)
                .build();
        HTTP.stub(
                GET, "/2.0/repositories/workspace", BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketRepository> items =
                call(api -> api.listRepositoriesInWorkspace("workspace").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace");
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace", "pagelen", "100");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace", "role");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace", "q");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace", "sort");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace");
    }

    @Test
    void listRepositoriesInWorkspace_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP) + "/2.0/repositories/workspace?page=2";
        final BitbucketPaginatedRepositories last = BitbucketPaginatedRepositoriesBuilder.builder(
                        RepositoriesCatalogFixtures.paginatedRepositories())
                .next(null)
                .build();
        final BitbucketPaginatedRepositories first =
                BitbucketPaginatedRepositoriesBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketRepository> items =
                call(api -> api.listRepositoriesInWorkspace("workspace").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace", 2);
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace", "page", "2");
    }

    @Test
    void getRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketRepository.class, "repository.json")));

        final Optional<BitbucketRepository> result = call(api -> api.getRepository("workspace", "repo_slug"));

        assertThat(result).contains(CommonCatalogFixtures.repository());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug");
    }

    @Test
    void getRepository_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/2.0/repositories/workspace/repo_slug", BitbucketApiStubSupport.notFound());

        final Optional<BitbucketRepository> result = call(api -> api.getRepository("workspace", "repo_slug"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug");
    }

    @Test
    void createRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketRepository.class, "repository.json")));

        final BitbucketRepository result = call(api ->
                api.createRepository("workspace", "repo_slug", RepositoriesCatalogFixtures.createRepositoryPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.repository());
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug");
        HTTP.verifyBody(
                POST,
                "/2.0/repositories/workspace/repo_slug",
                BitbucketApiStubSupport.json(RepositoriesCatalogFixtures.createRepositoryPayload()));
        HTTP.verifyHeader(POST, "/2.0/repositories/workspace/repo_slug", "Content-Type", "application/json");
    }

    @Test
    void createRepository_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/2.0/repositories/workspace/repo_slug", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketRepositoriesApi, Object> request = api ->
                api.createRepository("workspace", "repo_slug", RepositoriesCatalogFixtures.createRepositoryPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug");
    }

    @Test
    void createRepositoryWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketRepository.class, "repository.json")));

        final BitbucketRepository result = call(api -> api.createRepository("workspace", "repo_slug"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.repository());
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug");
        HTTP.verifyAbsentBody(POST, "/2.0/repositories/workspace/repo_slug");
    }

    @Test
    void createRepositoryWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/2.0/repositories/workspace/repo_slug", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketRepositoriesApi, Object> request =
                api -> api.createRepository("workspace", "repo_slug");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug");
    }

    @Test
    void updateRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketRepository.class, "repository.json")));

        final BitbucketRepository result = call(api ->
                api.updateRepository("workspace", "repo_slug", RepositoriesCatalogFixtures.updateRepositoryPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.repository());
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug");
        HTTP.verifyBody(
                PUT,
                "/2.0/repositories/workspace/repo_slug",
                BitbucketApiStubSupport.json(RepositoriesCatalogFixtures.updateRepositoryPayload()));
        HTTP.verifyHeader(PUT, "/2.0/repositories/workspace/repo_slug", "Content-Type", "application/json");
    }

    @Test
    void updateRepository_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/2.0/repositories/workspace/repo_slug", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketRepositoriesApi, Object> request = api ->
                api.updateRepository("workspace", "repo_slug", RepositoriesCatalogFixtures.updateRepositoryPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug");
    }

    @Test
    void updateRepositoryWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketRepository.class, "repository.json")));

        final BitbucketRepository result = call(api -> api.updateRepository("workspace", "repo_slug"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.repository());
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug");
        HTTP.verifyAbsentBody(PUT, "/2.0/repositories/workspace/repo_slug");
    }

    @Test
    void updateRepositoryWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/2.0/repositories/workspace/repo_slug", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketRepositoriesApi, Object> request =
                api -> api.updateRepository("workspace", "repo_slug");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug");
    }

    @Test
    void deleteRepository_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/2.0/repositories/workspace/repo_slug", BitbucketApiStubSupport.noContent());

        run(api -> api.deleteRepository("workspace", "repo_slug"));

        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug");
        HTTP.verifyNoQueryParam(DELETE, "/2.0/repositories/workspace/repo_slug", "redirect_to");
        HTTP.verifyAbsentBody(DELETE, "/2.0/repositories/workspace/repo_slug");
    }

    @Test
    void deleteRepository_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/2.0/repositories/workspace/repo_slug", BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketRepositoriesApi> request = api -> api.deleteRepository("workspace", "repo_slug");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug");
    }

    @Test
    void listRepositoryForks_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedRepositories page = BitbucketPaginatedRepositoriesBuilder.builder(
                        RepositoriesCatalogFixtures.paginatedRepositories())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/forks",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketRepository> items =
                call(api -> api.listRepositoryForks("workspace", "repo_slug").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/forks");
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/forks", "pagelen", "100");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/forks", "role");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/forks", "q");
        HTTP.verifyNoQueryParam(GET, "/2.0/repositories/workspace/repo_slug/forks", "sort");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/forks");
    }

    @Test
    void listRepositoryForks_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next =
                BitbucketApiStubSupport.baseUrl(HTTP) + "/2.0/repositories/workspace/repo_slug/forks?page=2";
        final BitbucketPaginatedRepositories last = BitbucketPaginatedRepositoriesBuilder.builder(
                        RepositoriesCatalogFixtures.paginatedRepositories())
                .next(null)
                .build();
        final BitbucketPaginatedRepositories first =
                BitbucketPaginatedRepositoriesBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/forks",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketRepository> items =
                call(api -> api.listRepositoryForks("workspace", "repo_slug").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/forks", 2);
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/forks", "page", "2");
    }

    @Test
    void createRepositoryFork_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/forks",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketRepository.class, "repository.json")));

        final BitbucketRepository result = call(api -> api.createRepositoryFork(
                "workspace", "repo_slug", RepositoriesCatalogFixtures.createRepositoryForkPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.repository());
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/forks");
        HTTP.verifyBody(
                POST,
                "/2.0/repositories/workspace/repo_slug/forks",
                BitbucketApiStubSupport.json(RepositoriesCatalogFixtures.createRepositoryForkPayload()));
        HTTP.verifyHeader(POST, "/2.0/repositories/workspace/repo_slug/forks", "Content-Type", "application/json");
    }

    @Test
    void createRepositoryFork_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/2.0/repositories/workspace/repo_slug/forks", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketRepositoriesApi, Object> request = api -> api.createRepositoryFork(
                "workspace", "repo_slug", RepositoriesCatalogFixtures.createRepositoryForkPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/forks");
    }

    @Test
    void createRepositoryForkWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/forks",
                BitbucketApiStubSupport.okJson(FileUtils.readString(BitbucketRepository.class, "repository.json")));

        final BitbucketRepository result = call(api -> api.createRepositoryFork("workspace", "repo_slug"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.repository());
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/forks");
        HTTP.verifyAbsentBody(POST, "/2.0/repositories/workspace/repo_slug/forks");
    }

    @Test
    void createRepositoryForkWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/2.0/repositories/workspace/repo_slug/forks", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketRepositoriesApi, Object> request =
                api -> api.createRepositoryFork("workspace", "repo_slug");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/forks");
    }

    @Test
    void listRepositoryHooks_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedWebhookSubscriptions page = BitbucketPaginatedWebhookSubscriptionsBuilder.builder(
                        CommonCatalogFixtures.paginatedWebhookSubscriptions())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/hooks",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketWebhookSubscription> items =
                call(api -> api.listRepositoryHooks("workspace", "repo_slug").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/hooks");
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/hooks", "pagelen", "100");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/hooks");
    }

    @Test
    void listRepositoryHooks_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next =
                BitbucketApiStubSupport.baseUrl(HTTP) + "/2.0/repositories/workspace/repo_slug/hooks?page=2";
        final BitbucketPaginatedWebhookSubscriptions last = BitbucketPaginatedWebhookSubscriptionsBuilder.builder(
                        CommonCatalogFixtures.paginatedWebhookSubscriptions())
                .next(null)
                .build();
        final BitbucketPaginatedWebhookSubscriptions first = BitbucketPaginatedWebhookSubscriptionsBuilder.builder(last)
                .next(next)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/hooks",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketWebhookSubscription> items =
                call(api -> api.listRepositoryHooks("workspace", "repo_slug").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/hooks", 2);
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/hooks", "page", "2");
    }

    @Test
    void createRepositoryHook_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/2.0/repositories/workspace/repo_slug/hooks",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketWebhookSubscription.class, "webhook-subscription.json")));

        final BitbucketWebhookSubscription result = call(api -> api.createRepositoryHook(
                "workspace", "repo_slug", RepositoriesCatalogFixtures.createRepositoryHookPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.webhookSubscription());
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/hooks");
        HTTP.verifyBody(
                POST,
                "/2.0/repositories/workspace/repo_slug/hooks",
                BitbucketApiStubSupport.json(RepositoriesCatalogFixtures.createRepositoryHookPayload()));
        HTTP.verifyHeader(POST, "/2.0/repositories/workspace/repo_slug/hooks", "Content-Type", "application/json");
    }

    @Test
    void createRepositoryHook_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/2.0/repositories/workspace/repo_slug/hooks", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketRepositoriesApi, Object> request = api -> api.createRepositoryHook(
                "workspace", "repo_slug", RepositoriesCatalogFixtures.createRepositoryHookPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(POST, "/2.0/repositories/workspace/repo_slug/hooks");
    }

    @Test
    void getRepositoryHook_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/hooks/uid",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketWebhookSubscription.class, "webhook-subscription.json")));

        final Optional<BitbucketWebhookSubscription> result =
                call(api -> api.getRepositoryHook("workspace", "repo_slug", "uid"));

        assertThat(result).contains(CommonCatalogFixtures.webhookSubscription());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/hooks/uid");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/hooks/uid");
    }

    @Test
    void getRepositoryHook_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/2.0/repositories/workspace/repo_slug/hooks/uid", BitbucketApiStubSupport.notFound());

        final Optional<BitbucketWebhookSubscription> result =
                call(api -> api.getRepositoryHook("workspace", "repo_slug", "uid"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/hooks/uid");
    }

    @Test
    void updateRepositoryHook_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/hooks/uid",
                BitbucketApiStubSupport.okJson(
                        FileUtils.readString(BitbucketWebhookSubscription.class, "webhook-subscription.json")));

        final BitbucketWebhookSubscription result = call(api -> api.updateRepositoryHook(
                "workspace", "repo_slug", "uid", RepositoriesCatalogFixtures.updateRepositoryHookPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.webhookSubscription());
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/hooks/uid");
        HTTP.verifyBody(
                PUT,
                "/2.0/repositories/workspace/repo_slug/hooks/uid",
                BitbucketApiStubSupport.json(RepositoriesCatalogFixtures.updateRepositoryHookPayload()));
        HTTP.verifyHeader(PUT, "/2.0/repositories/workspace/repo_slug/hooks/uid", "Content-Type", "application/json");
    }

    @Test
    void updateRepositoryHook_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/2.0/repositories/workspace/repo_slug/hooks/uid", BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketRepositoriesApi, Object> request = api -> api.updateRepositoryHook(
                "workspace", "repo_slug", "uid", RepositoriesCatalogFixtures.updateRepositoryHookPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/hooks/uid");
    }

    @Test
    void deleteRepositoryHook_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/2.0/repositories/workspace/repo_slug/hooks/uid", BitbucketApiStubSupport.noContent());

        run(api -> api.deleteRepositoryHook("workspace", "repo_slug", "uid"));

        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/hooks/uid");
        HTTP.verifyAbsentBody(DELETE, "/2.0/repositories/workspace/repo_slug/hooks/uid");
    }

    @Test
    void deleteRepositoryHook_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/2.0/repositories/workspace/repo_slug/hooks/uid", BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketRepositoriesApi> request =
                api -> api.deleteRepositoryHook("workspace", "repo_slug", "uid");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/hooks/uid");
    }

    @Test
    void getRepositorySettingsInheritance_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/override-settings",
                BitbucketApiStubSupport.okJson(FileUtils.readString(
                        BitbucketRepositoryInheritanceState.class, "repository-inheritance-state.json")));

        final Optional<BitbucketRepositoryInheritanceState> result =
                call(api -> api.getRepositorySettingsInheritance("workspace", "repo_slug"));

        assertThat(result).contains(RepositoriesCatalogFixtures.repositoryInheritanceState());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/override-settings");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/override-settings");
    }

    @Test
    void getRepositorySettingsInheritance_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/2.0/repositories/workspace/repo_slug/override-settings", BitbucketApiStubSupport.notFound());

        final Optional<BitbucketRepositoryInheritanceState> result =
                call(api -> api.getRepositorySettingsInheritance("workspace", "repo_slug"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/override-settings");
    }

    @Test
    void updateRepositorySettingsInheritance_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/2.0/repositories/workspace/repo_slug/override-settings", BitbucketApiStubSupport.noContent());

        run(api -> api.updateRepositorySettingsInheritance(
                "workspace", "repo_slug", RepositoriesCatalogFixtures.updateRepositorySettingsInheritancePayload()));

        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/override-settings");
        HTTP.verifyBody(
                PUT,
                "/2.0/repositories/workspace/repo_slug/override-settings",
                BitbucketApiStubSupport.json(RepositoriesCatalogFixtures.updateRepositorySettingsInheritancePayload()));
        HTTP.verifyHeader(
                PUT, "/2.0/repositories/workspace/repo_slug/override-settings", "Content-Type", "application/json");
    }

    @Test
    void updateRepositorySettingsInheritance_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/2.0/repositories/workspace/repo_slug/override-settings", BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketRepositoriesApi> request = api -> api.updateRepositorySettingsInheritance(
                "workspace", "repo_slug", RepositoriesCatalogFixtures.updateRepositorySettingsInheritancePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/override-settings");
    }

    @Test
    void listExplicitGroupPermissionsForRepository_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedRepositoryGroupPermissions page =
                BitbucketPaginatedRepositoryGroupPermissionsBuilder.builder(
                                RepositoriesCatalogFixtures.paginatedRepositoryGroupPermissions())
                        .next(null)
                        .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/permissions-config/groups",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketRepositoryGroupPermission> items =
                call(api -> api.listExplicitGroupPermissionsForRepository("workspace", "repo_slug")
                        .all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/permissions-config/groups");
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/permissions-config/groups", "pagelen", "100");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/permissions-config/groups");
    }

    @Test
    void listExplicitGroupPermissionsForRepository_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP)
                + "/2.0/repositories/workspace/repo_slug/permissions-config/groups?page=2";
        final BitbucketPaginatedRepositoryGroupPermissions last =
                BitbucketPaginatedRepositoryGroupPermissionsBuilder.builder(
                                RepositoriesCatalogFixtures.paginatedRepositoryGroupPermissions())
                        .next(null)
                        .build();
        final BitbucketPaginatedRepositoryGroupPermissions first =
                BitbucketPaginatedRepositoryGroupPermissionsBuilder.builder(last)
                        .next(next)
                        .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/permissions-config/groups",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketRepositoryGroupPermission> items =
                call(api -> api.listExplicitGroupPermissionsForRepository("workspace", "repo_slug")
                        .all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/permissions-config/groups", 2);
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/permissions-config/groups", "page", "2");
    }

    @Test
    void getExplicitGroupPermissionForRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/permissions-config/groups/group_slug",
                BitbucketApiStubSupport.okJson(FileUtils.readString(
                        BitbucketRepositoryGroupPermission.class, "repository-group-permission.json")));

        final Optional<BitbucketRepositoryGroupPermission> result =
                call(api -> api.getExplicitGroupPermissionForRepository("workspace", "repo_slug", "group_slug"));

        assertThat(result).contains(RepositoriesCatalogFixtures.repositoryGroupPermission());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/permissions-config/groups/group_slug");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/permissions-config/groups/group_slug");
    }

    @Test
    void getExplicitGroupPermissionForRepository_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/permissions-config/groups/group_slug",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketRepositoryGroupPermission> result =
                call(api -> api.getExplicitGroupPermissionForRepository("workspace", "repo_slug", "group_slug"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/permissions-config/groups/group_slug");
    }

    @Test
    void updateExplicitGroupPermissionForRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/permissions-config/groups/group_slug",
                BitbucketApiStubSupport.okJson(FileUtils.readString(
                        BitbucketRepositoryGroupPermission.class, "repository-group-permission.json")));

        final BitbucketRepositoryGroupPermission result = call(api -> api.updateExplicitGroupPermissionForRepository(
                "workspace",
                "repo_slug",
                "group_slug",
                RepositoriesCatalogFixtures.updateExplicitGroupPermissionForRepositoryPayload()));

        assertThat(result).isEqualTo(RepositoriesCatalogFixtures.repositoryGroupPermission());
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/permissions-config/groups/group_slug");
        HTTP.verifyBody(
                PUT,
                "/2.0/repositories/workspace/repo_slug/permissions-config/groups/group_slug",
                BitbucketApiStubSupport.json(
                        RepositoriesCatalogFixtures.updateExplicitGroupPermissionForRepositoryPayload()));
        HTTP.verifyHeader(
                PUT,
                "/2.0/repositories/workspace/repo_slug/permissions-config/groups/group_slug",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateExplicitGroupPermissionForRepository_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/permissions-config/groups/group_slug",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketRepositoriesApi, Object> request =
                api -> api.updateExplicitGroupPermissionForRepository(
                        "workspace",
                        "repo_slug",
                        "group_slug",
                        RepositoriesCatalogFixtures.updateExplicitGroupPermissionForRepositoryPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/permissions-config/groups/group_slug");
    }

    @Test
    void deleteExplicitGroupPermissionForRepository_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/permissions-config/groups/group_slug",
                BitbucketApiStubSupport.noContent());

        run(api -> api.deleteExplicitGroupPermissionForRepository("workspace", "repo_slug", "group_slug"));

        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/permissions-config/groups/group_slug");
        HTTP.verifyAbsentBody(DELETE, "/2.0/repositories/workspace/repo_slug/permissions-config/groups/group_slug");
    }

    @Test
    void deleteExplicitGroupPermissionForRepository_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/permissions-config/groups/group_slug",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketRepositoriesApi> request =
                api -> api.deleteExplicitGroupPermissionForRepository("workspace", "repo_slug", "group_slug");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/permissions-config/groups/group_slug");
    }

    @Test
    void listExplicitUserPermissionsForRepository_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedRepositoryUserPermissions page =
                BitbucketPaginatedRepositoryUserPermissionsBuilder.builder(
                                RepositoriesCatalogFixtures.paginatedRepositoryUserPermissions())
                        .next(null)
                        .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/permissions-config/users",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketRepositoryUserPermission> items =
                call(api -> api.listExplicitUserPermissionsForRepository("workspace", "repo_slug")
                        .all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/permissions-config/users");
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/permissions-config/users", "pagelen", "100");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/permissions-config/users");
    }

    @Test
    void listExplicitUserPermissionsForRepository_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP)
                + "/2.0/repositories/workspace/repo_slug/permissions-config/users?page=2";
        final BitbucketPaginatedRepositoryUserPermissions last =
                BitbucketPaginatedRepositoryUserPermissionsBuilder.builder(
                                RepositoriesCatalogFixtures.paginatedRepositoryUserPermissions())
                        .next(null)
                        .build();
        final BitbucketPaginatedRepositoryUserPermissions first =
                BitbucketPaginatedRepositoryUserPermissionsBuilder.builder(last)
                        .next(next)
                        .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/permissions-config/users",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketRepositoryUserPermission> items =
                call(api -> api.listExplicitUserPermissionsForRepository("workspace", "repo_slug")
                        .all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/permissions-config/users", 2);
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/permissions-config/users", "page", "2");
    }

    @Test
    void getExplicitUserPermissionForRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/permissions-config/users/selected_user_id",
                BitbucketApiStubSupport.okJson(FileUtils.readString(
                        BitbucketRepositoryUserPermission.class, "repository-user-permission.json")));

        final Optional<BitbucketRepositoryUserPermission> result =
                call(api -> api.getExplicitUserPermissionForRepository("workspace", "repo_slug", "selected_user_id"));

        assertThat(result).contains(RepositoriesCatalogFixtures.repositoryUserPermission());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/permissions-config/users/selected_user_id");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/permissions-config/users/selected_user_id");
    }

    @Test
    void getExplicitUserPermissionForRepository_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/permissions-config/users/selected_user_id",
                BitbucketApiStubSupport.notFound());

        final Optional<BitbucketRepositoryUserPermission> result =
                call(api -> api.getExplicitUserPermissionForRepository("workspace", "repo_slug", "selected_user_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/permissions-config/users/selected_user_id");
    }

    @Test
    void updateExplicitUserPermissionForRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/permissions-config/users/selected_user_id",
                BitbucketApiStubSupport.okJson(FileUtils.readString(
                        BitbucketRepositoryUserPermission.class, "repository-user-permission.json")));

        final BitbucketRepositoryUserPermission result = call(api -> api.updateExplicitUserPermissionForRepository(
                "workspace",
                "repo_slug",
                "selected_user_id",
                RepositoriesCatalogFixtures.updateExplicitUserPermissionForRepositoryPayload()));

        assertThat(result).isEqualTo(RepositoriesCatalogFixtures.repositoryUserPermission());
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/permissions-config/users/selected_user_id");
        HTTP.verifyBody(
                PUT,
                "/2.0/repositories/workspace/repo_slug/permissions-config/users/selected_user_id",
                BitbucketApiStubSupport.json(
                        RepositoriesCatalogFixtures.updateExplicitUserPermissionForRepositoryPayload()));
        HTTP.verifyHeader(
                PUT,
                "/2.0/repositories/workspace/repo_slug/permissions-config/users/selected_user_id",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateExplicitUserPermissionForRepository_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/2.0/repositories/workspace/repo_slug/permissions-config/users/selected_user_id",
                BitbucketApiStubSupport.notFound());
        final IoFunction<BitbucketRepositoriesApi, Object> request =
                api -> api.updateExplicitUserPermissionForRepository(
                        "workspace",
                        "repo_slug",
                        "selected_user_id",
                        RepositoriesCatalogFixtures.updateExplicitUserPermissionForRepositoryPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(PUT, "/2.0/repositories/workspace/repo_slug/permissions-config/users/selected_user_id");
    }

    @Test
    void deleteExplicitUserPermissionForRepository_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/permissions-config/users/selected_user_id",
                BitbucketApiStubSupport.noContent());

        run(api -> api.deleteExplicitUserPermissionForRepository("workspace", "repo_slug", "selected_user_id"));

        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/permissions-config/users/selected_user_id");
        HTTP.verifyAbsentBody(
                DELETE, "/2.0/repositories/workspace/repo_slug/permissions-config/users/selected_user_id");
    }

    @Test
    void deleteExplicitUserPermissionForRepository_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/2.0/repositories/workspace/repo_slug/permissions-config/users/selected_user_id",
                BitbucketApiStubSupport.notFound());
        final IoConsumer<BitbucketRepositoriesApi> request =
                api -> api.deleteExplicitUserPermissionForRepository("workspace", "repo_slug", "selected_user_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/2.0/repositories/workspace/repo_slug/permissions-config/users/selected_user_id");
    }

    @Test
    void listRepositoryWatchers_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage() throws Exception {
        final BitbucketPaginatedAccounts page = BitbucketPaginatedAccountsBuilder.builder(
                        CommonCatalogFixtures.paginatedAccounts())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/watchers",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketAccount> items =
                call(api -> api.listRepositoryWatchers("workspace", "repo_slug").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/watchers");
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/watchers", "pagelen", "100");
        HTTP.verifyAbsentBody(GET, "/2.0/repositories/workspace/repo_slug/watchers");
    }

    @Test
    void listRepositoryWatchers_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next =
                BitbucketApiStubSupport.baseUrl(HTTP) + "/2.0/repositories/workspace/repo_slug/watchers?page=2";
        final BitbucketPaginatedAccounts last = BitbucketPaginatedAccountsBuilder.builder(
                        CommonCatalogFixtures.paginatedAccounts())
                .next(null)
                .build();
        final BitbucketPaginatedAccounts first =
                BitbucketPaginatedAccountsBuilder.builder(last).next(next).build();
        HTTP.stub(
                GET,
                "/2.0/repositories/workspace/repo_slug/watchers",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketAccount> items =
                call(api -> api.listRepositoryWatchers("workspace", "repo_slug").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/repositories/workspace/repo_slug/watchers", 2);
        HTTP.verifyQueryParam(GET, "/2.0/repositories/workspace/repo_slug/watchers", "page", "2");
    }

    @Test
    void listRepositoryPermissionsInWorkspaceForUser_shouldReadTheOnlyPage_whenTheBodyNamesNoNextPage()
            throws Exception {
        final BitbucketPaginatedRepositoryPermissions page = BitbucketPaginatedRepositoryPermissionsBuilder.builder(
                        CommonCatalogFixtures.paginatedRepositoryPermissions())
                .next(null)
                .build();
        HTTP.stub(
                GET,
                "/2.0/user/workspaces/workspace/permissions/repositories",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(page)));

        final List<BitbucketRepositoryPermission> items = call(api ->
                api.listRepositoryPermissionsInWorkspaceForUser("workspace").all());

        assertThat(items).containsExactlyElementsOf(page.values());
        HTTP.verifyRequested(GET, "/2.0/user/workspaces/workspace/permissions/repositories");
        HTTP.verifyQueryParam(GET, "/2.0/user/workspaces/workspace/permissions/repositories", "pagelen", "100");
        HTTP.verifyNoQueryParam(GET, "/2.0/user/workspaces/workspace/permissions/repositories", "q");
        HTTP.verifyNoQueryParam(GET, "/2.0/user/workspaces/workspace/permissions/repositories", "sort");
        HTTP.verifyAbsentBody(GET, "/2.0/user/workspaces/workspace/permissions/repositories");
    }

    @Test
    void listRepositoryPermissionsInWorkspaceForUser_shouldReadTheNextPage_whenTheBodyNamesIt() throws Exception {
        final String next = BitbucketApiStubSupport.baseUrl(HTTP)
                + "/2.0/user/workspaces/workspace/permissions/repositories?page=2";
        final BitbucketPaginatedRepositoryPermissions last = BitbucketPaginatedRepositoryPermissionsBuilder.builder(
                        CommonCatalogFixtures.paginatedRepositoryPermissions())
                .next(null)
                .build();
        final BitbucketPaginatedRepositoryPermissions first = BitbucketPaginatedRepositoryPermissionsBuilder.builder(
                        last)
                .next(next)
                .build();
        HTTP.stub(
                GET,
                "/2.0/user/workspaces/workspace/permissions/repositories",
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(first)),
                BitbucketApiStubSupport.okJson(BitbucketApiStubSupport.json(last)));

        final List<BitbucketRepositoryPermission> items = call(api ->
                api.listRepositoryPermissionsInWorkspaceForUser("workspace").all());

        assertThat(items)
                .containsExactlyElementsOf(Stream.concat(first.values().stream(), last.values().stream())
                        .toList());
        HTTP.verifyRequested(GET, "/2.0/user/workspaces/workspace/permissions/repositories", 2);
        HTTP.verifyQueryParam(GET, "/2.0/user/workspaces/workspace/permissions/repositories", "page", "2");
    }
}
