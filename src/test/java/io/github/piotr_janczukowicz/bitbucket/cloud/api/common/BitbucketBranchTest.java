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
class BitbucketBranchTest {

    @Test
    void constructor_shouldCopyMergeStrategies_whenSourceChanges() {
        final List<BitbucketBranchMergeStrategy> source =
                new ArrayList<>(List.of(BitbucketBranchMergeStrategy.MERGE_COMMIT));
        final BitbucketBranch value = BitbucketBranchBuilder.builder(CommonCatalogFixtures.branch())
                .mergeStrategies(source)
                .build();

        source.clear();

        assertThat(value.mergeStrategies()).isEqualTo(List.of(BitbucketBranchMergeStrategy.MERGE_COMMIT));
    }

    @Test
    void constructor_shouldKeepANullValue_whenAdditionalPropertiesHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final BitbucketBranch value = BitbucketBranchBuilder.builder(CommonCatalogFixtures.branch())
                .additionalProperties(values)
                .build();

        assertThat(value.additionalProperties()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyAdditionalProperties_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final BitbucketBranch value = BitbucketBranchBuilder.builder(CommonCatalogFixtures.branch())
                .additionalProperties(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.additionalProperties()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketBranch value = BitbucketBranchBuilder.builder(CommonCatalogFixtures.branch())
                .additionalProperties(null)
                .build();

        assertThat(value.additionalProperties()).isEmpty();
    }

    @Test
    void constructor_shouldRefuseANamedKey_whenAdditionalPropertiesHoldsType() {
        final BitbucketBranchBuilder builder = BitbucketBranchBuilder.builder(CommonCatalogFixtures.branch())
                .additionalProperties(Map.of("type", "value"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("type");
    }
}
