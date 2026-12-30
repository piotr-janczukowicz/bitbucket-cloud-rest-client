package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketBranchingModelTest {

    @Test
    void constructor_shouldLeaveBranchTypesNull_whenBranchTypesIsNull() {
        final BitbucketBranchingModel value = BitbucketBranchingModelBuilder.builder(
                        BranchingModelCatalogFixtures.branchingModel())
                .branchTypes(null)
                .build();

        assertThat(value.branchTypes()).isNull();
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketBranchingModel value = BitbucketBranchingModelBuilder.builder(
                        BranchingModelCatalogFixtures.branchingModel())
                .additionalProperties(null)
                .build();

        assertThat(value.additionalProperties()).isEmpty();
    }
}
