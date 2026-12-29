package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketParticipant;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketCreatePullRequestPayloadTest {

    @Test
    void constructor_shouldRefuse_whenCommentCountIsBelowTheMinimum() {
        final BitbucketCreatePullRequestPayloadBuilder builder = BitbucketCreatePullRequestPayloadBuilder.builder(
                        PullRequestsCatalogFixtures.createPullRequestPayload())
                .commentCount(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenCommentCountIsTheMinimum() {
        final BitbucketCreatePullRequestPayloadBuilder builder = BitbucketCreatePullRequestPayloadBuilder.builder(
                        PullRequestsCatalogFixtures.createPullRequestPayload())
                .commentCount(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenTaskCountIsBelowTheMinimum() {
        final BitbucketCreatePullRequestPayloadBuilder builder = BitbucketCreatePullRequestPayloadBuilder.builder(
                        PullRequestsCatalogFixtures.createPullRequestPayload())
                .taskCount(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenTaskCountIsTheMinimum() {
        final BitbucketCreatePullRequestPayloadBuilder builder = BitbucketCreatePullRequestPayloadBuilder.builder(
                        PullRequestsCatalogFixtures.createPullRequestPayload())
                .taskCount(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldCopyReviewers_whenSourceChanges() {
        final List<BitbucketAccount> source = new ArrayList<>(List.of(CommonCatalogFixtures.account()));
        final BitbucketCreatePullRequestPayload value = BitbucketCreatePullRequestPayloadBuilder.builder(
                        PullRequestsCatalogFixtures.createPullRequestPayload())
                .reviewers(source)
                .build();

        source.clear();

        assertThat(value.reviewers()).isEqualTo(List.of(CommonCatalogFixtures.account()));
    }

    @Test
    void constructor_shouldCopyParticipants_whenSourceChanges() {
        final List<BitbucketParticipant> source = new ArrayList<>(List.of(CommonCatalogFixtures.participant()));
        final BitbucketCreatePullRequestPayload value = BitbucketCreatePullRequestPayloadBuilder.builder(
                        PullRequestsCatalogFixtures.createPullRequestPayload())
                .participants(source)
                .build();

        source.clear();

        assertThat(value.participants()).isEqualTo(List.of(CommonCatalogFixtures.participant()));
    }

    @Test
    void constructor_shouldKeepANullValue_whenAdditionalPropertiesHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final BitbucketCreatePullRequestPayload value = BitbucketCreatePullRequestPayloadBuilder.builder(
                        PullRequestsCatalogFixtures.createPullRequestPayload())
                .additionalProperties(values)
                .build();

        assertThat(value.additionalProperties()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyAdditionalProperties_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final BitbucketCreatePullRequestPayload value = BitbucketCreatePullRequestPayloadBuilder.builder(
                        PullRequestsCatalogFixtures.createPullRequestPayload())
                .additionalProperties(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.additionalProperties()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketCreatePullRequestPayload value = BitbucketCreatePullRequestPayloadBuilder.builder(
                        PullRequestsCatalogFixtures.createPullRequestPayload())
                .additionalProperties(null)
                .build();

        assertThat(value.additionalProperties()).isEmpty();
    }

    @Test
    void constructor_shouldRefuseANamedKey_whenAdditionalPropertiesHoldsType() {
        final BitbucketCreatePullRequestPayloadBuilder builder = BitbucketCreatePullRequestPayloadBuilder.builder(
                        PullRequestsCatalogFixtures.createPullRequestPayload())
                .additionalProperties(Map.of("type", "value"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("type");
    }
}
