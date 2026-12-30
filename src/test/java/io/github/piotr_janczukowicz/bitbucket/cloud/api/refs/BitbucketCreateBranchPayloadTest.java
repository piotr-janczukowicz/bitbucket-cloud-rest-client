package io.github.piotr_janczukowicz.bitbucket.cloud.api.refs;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketCreateBranchPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final BitbucketCreateBranchPayloadBuilder builder = BitbucketCreateBranchPayloadBuilder.builder(
                        RefsCatalogFixtures.createBranchPayload())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenTargetIsNull() {
        final BitbucketCreateBranchPayloadBuilder builder = BitbucketCreateBranchPayloadBuilder.builder(
                        RefsCatalogFixtures.createBranchPayload())
                .target(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("target");
    }
}
