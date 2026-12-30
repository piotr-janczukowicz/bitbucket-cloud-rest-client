package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketBranchingModelDevelopmentTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final BitbucketBranchingModelDevelopmentBuilder builder = BitbucketBranchingModelDevelopmentBuilder.builder(
                        BranchingModelCatalogFixtures.branchingModelDevelopment())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }
}
