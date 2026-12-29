package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketEffectiveRepoBranchingModelProductionTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final BitbucketEffectiveRepoBranchingModelProductionBuilder builder =
                BitbucketEffectiveRepoBranchingModelProductionBuilder.builder(
                                BranchingModelCatalogFixtures.effectiveRepoBranchingModelProduction())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }
}
