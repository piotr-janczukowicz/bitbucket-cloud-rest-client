package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketProjectBranchingModelDevelopmentTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final BitbucketProjectBranchingModelDevelopmentBuilder builder =
                BitbucketProjectBranchingModelDevelopmentBuilder.builder(
                                BranchingModelCatalogFixtures.projectBranchingModelDevelopment())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }
}
