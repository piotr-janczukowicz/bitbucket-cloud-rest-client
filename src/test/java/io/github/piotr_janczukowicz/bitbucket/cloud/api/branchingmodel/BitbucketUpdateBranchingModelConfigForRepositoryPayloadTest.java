package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketUpdateBranchingModelConfigForRepositoryPayloadTest {

    @Test
    void constructor_shouldLeaveBranchTypesNull_whenBranchTypesIsNull() {
        final BitbucketUpdateBranchingModelConfigForRepositoryPayload value =
                BitbucketUpdateBranchingModelConfigForRepositoryPayloadBuilder.builder(
                                BranchingModelCatalogFixtures.updateBranchingModelConfigForRepositoryPayload())
                        .branchTypes(null)
                        .build();

        assertThat(value.branchTypes()).isNull();
    }

    @Test
    void constructor_shouldCopyBranchTypes_whenSourceChanges() {
        final List<BitbucketBranchingModelSettingsBranchType> source =
                new ArrayList<>(List.of(BranchingModelCatalogFixtures.branchingModelSettingsBranchType()));
        final BitbucketUpdateBranchingModelConfigForRepositoryPayload value =
                BitbucketUpdateBranchingModelConfigForRepositoryPayloadBuilder.builder(
                                BranchingModelCatalogFixtures.updateBranchingModelConfigForRepositoryPayload())
                        .branchTypes(source)
                        .build();

        source.clear();

        assertThat(value.branchTypes())
                .isEqualTo(List.of(BranchingModelCatalogFixtures.branchingModelSettingsBranchType()));
    }

    @Test
    void constructor_shouldKeepANullValue_whenAdditionalPropertiesHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final BitbucketUpdateBranchingModelConfigForRepositoryPayload value =
                BitbucketUpdateBranchingModelConfigForRepositoryPayloadBuilder.builder(
                                BranchingModelCatalogFixtures.updateBranchingModelConfigForRepositoryPayload())
                        .additionalProperties(values)
                        .build();

        assertThat(value.additionalProperties()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyAdditionalProperties_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final BitbucketUpdateBranchingModelConfigForRepositoryPayload value =
                BitbucketUpdateBranchingModelConfigForRepositoryPayloadBuilder.builder(
                                BranchingModelCatalogFixtures.updateBranchingModelConfigForRepositoryPayload())
                        .additionalProperties(source)
                        .build();

        source.clear();
        nested.clear();

        assertThat(value.additionalProperties()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketUpdateBranchingModelConfigForRepositoryPayload value =
                BitbucketUpdateBranchingModelConfigForRepositoryPayloadBuilder.builder(
                                BranchingModelCatalogFixtures.updateBranchingModelConfigForRepositoryPayload())
                        .additionalProperties(null)
                        .build();

        assertThat(value.additionalProperties()).isEmpty();
    }

    @Test
    void constructor_shouldRefuseANamedKey_whenAdditionalPropertiesHoldsType() {
        final BitbucketUpdateBranchingModelConfigForRepositoryPayloadBuilder builder =
                BitbucketUpdateBranchingModelConfigForRepositoryPayloadBuilder.builder(
                                BranchingModelCatalogFixtures.updateBranchingModelConfigForRepositoryPayload())
                        .additionalProperties(Map.of("type", "value"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("type");
    }
}
