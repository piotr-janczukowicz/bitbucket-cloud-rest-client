package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketWebhookSubscriptionEvent;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketCreateRepositoryHookPayloadTest {

    @Test
    void constructor_shouldRefuse_whenEventsHasTooFewItems() {
        final BitbucketCreateRepositoryHookPayloadBuilder builder = BitbucketCreateRepositoryHookPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.createRepositoryHookPayload())
                .events(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveEventsNull_whenEventsIsNull() {
        final BitbucketCreateRepositoryHookPayload value = BitbucketCreateRepositoryHookPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.createRepositoryHookPayload())
                .events(null)
                .build();

        assertThat(value.events()).isNull();
    }

    @Test
    void constructor_shouldCopyEvents_whenSourceChanges() {
        final List<BitbucketWebhookSubscriptionEvent> source =
                new ArrayList<>(List.of(BitbucketWebhookSubscriptionEvent.ISSUE_COMMENT_CREATED));
        final BitbucketCreateRepositoryHookPayload value = BitbucketCreateRepositoryHookPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.createRepositoryHookPayload())
                .events(source)
                .build();

        source.clear();

        assertThat(value.events()).isEqualTo(List.of(BitbucketWebhookSubscriptionEvent.ISSUE_COMMENT_CREATED));
    }

    @Test
    void constructor_shouldRefuse_whenSecretIsTooLong() {
        final BitbucketCreateRepositoryHookPayloadBuilder builder = BitbucketCreateRepositoryHookPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.createRepositoryHookPayload())
                .secret("x".repeat(129));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSecretHasTheMaximumLength() {
        final BitbucketCreateRepositoryHookPayloadBuilder builder = BitbucketCreateRepositoryHookPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.createRepositoryHookPayload())
                .secret("x".repeat(128));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenAdditionalPropertiesHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final BitbucketCreateRepositoryHookPayload value = BitbucketCreateRepositoryHookPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.createRepositoryHookPayload())
                .additionalProperties(values)
                .build();

        assertThat(value.additionalProperties()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyAdditionalProperties_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final BitbucketCreateRepositoryHookPayload value = BitbucketCreateRepositoryHookPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.createRepositoryHookPayload())
                .additionalProperties(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.additionalProperties()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketCreateRepositoryHookPayload value = BitbucketCreateRepositoryHookPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.createRepositoryHookPayload())
                .additionalProperties(null)
                .build();

        assertThat(value.additionalProperties()).isEmpty();
    }

    @Test
    void constructor_shouldRefuseANamedKey_whenAdditionalPropertiesHoldsType() {
        final BitbucketCreateRepositoryHookPayloadBuilder builder = BitbucketCreateRepositoryHookPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.createRepositoryHookPayload())
                .additionalProperties(Map.of("type", "value"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("type");
    }

    @Test
    void toString_shouldMaskTheValue_whenSecretIsACredential() {
        final BitbucketCreateRepositoryHookPayload value = BitbucketCreateRepositoryHookPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.createRepositoryHookPayload())
                .secret("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("secret=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.secret()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
