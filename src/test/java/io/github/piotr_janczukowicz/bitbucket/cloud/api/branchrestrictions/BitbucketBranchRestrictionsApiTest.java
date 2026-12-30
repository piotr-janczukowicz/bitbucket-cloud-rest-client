package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchrestrictions;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.bitbucket.client.exception.BitbucketNotFoundException;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPage;
import io.github.piotr_janczukowicz.bitbucket.pagination.BitbucketPageRequest;
import io.github.piotr_janczukowicz.bitbucket.test.BitbucketApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class BitbucketBranchRestrictionsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private BitbucketBranchRestrictionsApi api() {
        return new BitbucketBranchRestrictionsApi(BitbucketApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new BitbucketBranchRestrictionsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listBranchRestrictions_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedBranchRestrictions.class, "paginated-branch-restrictions.json")));

        final BitbucketPage<BitbucketBranchRestriction> page = api().listBranchRestrictions("workspace", "repo_slug");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(BranchRestrictionsCatalogFixtures.paginatedBranchRestrictions()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/branch-restrictions");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
        });
    }

    @Test
    void listBranchRestrictions_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedBranchRestrictions.class, "paginated-branch-restrictions.json")));

        final BitbucketPage<BitbucketBranchRestriction> page = api().listBranchRestrictions(
                        "workspace", "repo_slug", BranchRestrictionsCatalogFixtures.listBranchRestrictionsFilter());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(BranchRestrictionsCatalogFixtures.paginatedBranchRestrictions()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/branch-restrictions");
            softly.assertThat(request.uri()).hasParameter("pagelen", "100");
            softly.assertThat(request.uri()).hasParameter("kind", "kind");
        });
    }

    @Test
    void listBranchRestrictions_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedBranchRestrictions.class, "paginated-branch-restrictions.json")));

        final BitbucketPage<BitbucketBranchRestriction> page =
                api().listBranchRestrictions("workspace", "repo_slug", BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(BranchRestrictionsCatalogFixtures.paginatedBranchRestrictions()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/branch-restrictions");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
        });
    }

    @Test
    void listBranchRestrictions_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                BitbucketPaginatedBranchRestrictions.class, "paginated-branch-restrictions.json")));

        final BitbucketPage<BitbucketBranchRestriction> page = api().listBranchRestrictions(
                        "workspace",
                        "repo_slug",
                        BranchRestrictionsCatalogFixtures.listBranchRestrictionsFilter(),
                        BitbucketPageRequest.byPage(2));
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(BranchRestrictionsCatalogFixtures.paginatedBranchRestrictions()
                            .values());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/branch-restrictions");
            softly.assertThat(request.uri()).hasParameter("pagelen", "2");
            softly.assertThat(request.uri()).hasParameter("kind", "kind");
        });
    }

    @Test
    void listBranchRestrictions_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final BitbucketBranchRestrictionsApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.listBranchRestrictions("workspace", "repo_slug", (BitbucketListBranchRestrictionsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listBranchRestrictions_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final BitbucketBranchRestrictionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listBranchRestrictions("workspace", "repo_slug", (BitbucketPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listBranchRestrictions_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketBranchRestrictionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listBranchRestrictions(value, "repo_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createBranchRestrictionRule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketBranchRestriction.class, "branch-restriction.json")));

        final BitbucketBranchRestriction result = api().createBranchRestrictionRule(
                        "workspace",
                        "repo_slug",
                        BranchRestrictionsCatalogFixtures.createBranchRestrictionRulePayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BranchRestrictionsCatalogFixtures.branchRestriction());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("POST /2.0/repositories/workspace/repo_slug/branch-restrictions");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createBranchRestrictionRule_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createBranchRestrictionRule(
                        "workspace",
                        "repo_slug",
                        BranchRestrictionsCatalogFixtures.createBranchRestrictionRulePayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void createBranchRestrictionRule_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketBranchRestrictionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createBranchRestrictionRule("workspace", "repo_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createBranchRestrictionRule_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketBranchRestrictionsApi api = api();
        final BitbucketCreateBranchRestrictionRulePayload payload =
                BranchRestrictionsCatalogFixtures.createBranchRestrictionRulePayload();

        final Throwable thrown = catchThrowable(() -> api.createBranchRestrictionRule(value, "repo_slug", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getBranchRestrictionRule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketBranchRestriction.class, "branch-restriction.json")));

        final Optional<BitbucketBranchRestriction> result =
                api().getBranchRestrictionRule("workspace", "repo_slug", "group/sub/project");
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(BranchRestrictionsCatalogFixtures.branchRestriction());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("GET /2.0/repositories/workspace/repo_slug/branch-restrictions/group%2Fsub%2Fproject");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getBranchRestrictionRule_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<BitbucketBranchRestriction> result =
                api().getBranchRestrictionRule("workspace", "repo_slug", "group/sub/project");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getBranchRestrictionRule_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketBranchRestrictionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getBranchRestrictionRule(value, "repo_slug", "group/sub/project"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateBranchRestrictionRule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(BitbucketBranchRestriction.class, "branch-restriction.json")));

        final BitbucketBranchRestriction result = api().updateBranchRestrictionRule(
                        "workspace",
                        "repo_slug",
                        "group/sub/project",
                        BranchRestrictionsCatalogFixtures.updateBranchRestrictionRulePayload());
        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BranchRestrictionsCatalogFixtures.branchRestriction());
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo("PUT /2.0/repositories/workspace/repo_slug/branch-restrictions/group%2Fsub%2Fproject");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateBranchRestrictionRule_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateBranchRestrictionRule(
                        "workspace",
                        "repo_slug",
                        "group/sub/project",
                        BranchRestrictionsCatalogFixtures.updateBranchRestrictionRulePayload()));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @Test
    void updateBranchRestrictionRule_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final BitbucketBranchRestrictionsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.updateBranchRestrictionRule("workspace", "repo_slug", "group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateBranchRestrictionRule_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketBranchRestrictionsApi api = api();
        final BitbucketUpdateBranchRestrictionRulePayload payload =
                BranchRestrictionsCatalogFixtures.updateBranchRestrictionRulePayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateBranchRestrictionRule(value, "repo_slug", "group/sub/project", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteBranchRestrictionRule_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteBranchRestrictionRule("workspace", "repo_slug", "group/sub/project");

        final HttpRequest request = BitbucketApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(BitbucketApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /2.0/repositories/workspace/repo_slug/branch-restrictions/group%2Fsub%2Fproject");
            softly.assertThat(BitbucketApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteBranchRestrictionRule_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteBranchRestrictionRule("workspace", "repo_slug", "group/sub/project"));

        assertThat(thrown).isInstanceOf(BitbucketNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteBranchRestrictionRule_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final BitbucketBranchRestrictionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteBranchRestrictionRule(value, "repo_slug", "group/sub/project"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("workspace");
        BitbucketApiTestClients.verifyNoRequest(transport);
    }
}
