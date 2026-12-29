package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketCommitTest {

    @Test
    void constructor_shouldRefuse_whenHashDoesNotMatchThePattern() {
        final BitbucketCommitBuilder builder =
                BitbucketCommitBuilder.builder(CommonCatalogFixtures.commit()).hash("x");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("hash");
    }

    @Test
    void constructor_shouldCopyParents_whenSourceChanges() {
        final List<BitbucketBaseCommit> source = new ArrayList<>(List.of(CommonCatalogFixtures.commit()));
        final BitbucketCommit value = BitbucketCommitBuilder.builder(CommonCatalogFixtures.commit())
                .parents(source)
                .build();

        source.clear();

        assertThat(value.parents()).isEqualTo(List.of(CommonCatalogFixtures.commit()));
    }

    @Test
    void constructor_shouldCopyParticipants_whenSourceChanges() {
        final List<BitbucketParticipant> source = new ArrayList<>(List.of(CommonCatalogFixtures.participant()));
        final BitbucketCommit value = BitbucketCommitBuilder.builder(CommonCatalogFixtures.commit())
                .participants(source)
                .build();

        source.clear();

        assertThat(value.participants()).isEqualTo(List.of(CommonCatalogFixtures.participant()));
    }

    @Test
    void constructor_shouldKeepANullValue_whenAdditionalPropertiesHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final BitbucketCommit value = BitbucketCommitBuilder.builder(CommonCatalogFixtures.commit())
                .additionalProperties(values)
                .build();

        assertThat(value.additionalProperties()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyAdditionalProperties_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final BitbucketCommit value = BitbucketCommitBuilder.builder(CommonCatalogFixtures.commit())
                .additionalProperties(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.additionalProperties()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketCommit value = BitbucketCommitBuilder.builder(CommonCatalogFixtures.commit())
                .additionalProperties(null)
                .build();

        assertThat(value.additionalProperties()).isEmpty();
    }

    @Test
    void constructor_shouldRefuseANamedKey_whenAdditionalPropertiesHoldsType() {
        final BitbucketCommitBuilder builder = BitbucketCommitBuilder.builder(CommonCatalogFixtures.commit())
                .additionalProperties(Map.of("type", "value"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("type");
    }
}
