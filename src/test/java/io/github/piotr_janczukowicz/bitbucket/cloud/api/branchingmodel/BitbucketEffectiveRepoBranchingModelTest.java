package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketEffectiveRepoBranchingModelTest {

    @Test
    void constructor_shouldLeaveBranchTypesNull_whenBranchTypesIsNull() {
        final BitbucketEffectiveRepoBranchingModel value = BitbucketEffectiveRepoBranchingModelBuilder.builder(
                        BranchingModelCatalogFixtures.effectiveRepoBranchingModel())
                .branchTypes(null)
                .build();

        assertThat(value.branchTypes()).isNull();
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketEffectiveRepoBranchingModel value = BitbucketEffectiveRepoBranchingModelBuilder.builder(
                        BranchingModelCatalogFixtures.effectiveRepoBranchingModel())
                .additionalProperties(null)
                .build();

        assertThat(value.additionalProperties()).isEmpty();
    }
}
