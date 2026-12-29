package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketBranchingModelSettingsBranchTypeTest {

    @Test
    void constructor_shouldRefuseNull_whenKindIsNull() {
        final BitbucketBranchingModelSettingsBranchTypeBuilder builder =
                BitbucketBranchingModelSettingsBranchTypeBuilder.builder(
                                BranchingModelCatalogFixtures.branchingModelSettingsBranchType())
                        .kind(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("kind");
    }
}
