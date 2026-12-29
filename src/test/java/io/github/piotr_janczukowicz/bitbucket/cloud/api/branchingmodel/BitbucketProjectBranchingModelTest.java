package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketProjectBranchingModelTest {

    @Test
    void constructor_shouldLeaveBranchTypesNull_whenBranchTypesIsNull() {
        final BitbucketProjectBranchingModel value = BitbucketProjectBranchingModelBuilder.builder(
                        BranchingModelCatalogFixtures.projectBranchingModel())
                .branchTypes(null)
                .build();

        assertThat(value.branchTypes()).isNull();
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketProjectBranchingModel value = BitbucketProjectBranchingModelBuilder.builder(
                        BranchingModelCatalogFixtures.projectBranchingModel())
                .additionalProperties(null)
                .build();

        assertThat(value.additionalProperties()).isEmpty();
    }
}
