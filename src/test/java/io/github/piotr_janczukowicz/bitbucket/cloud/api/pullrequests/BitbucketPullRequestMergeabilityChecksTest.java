package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPullRequestMergeabilityChecksTest {

    @Test
    void constructor_shouldRefuse_whenSizeIsBelowTheMinimum() {
        final BitbucketPullRequestMergeabilityChecksBuilder builder =
                BitbucketPullRequestMergeabilityChecksBuilder.builder(
                                PullRequestsCatalogFixtures.pullRequestMergeabilityChecks())
                        .size(-1L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSizeIsTheMinimum() {
        final BitbucketPullRequestMergeabilityChecksBuilder builder =
                BitbucketPullRequestMergeabilityChecksBuilder.builder(
                                PullRequestsCatalogFixtures.pullRequestMergeabilityChecks())
                        .size(0L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuseNull_whenValuesIsNull() {
        final BitbucketPullRequestMergeabilityChecksBuilder builder =
                BitbucketPullRequestMergeabilityChecksBuilder.builder(
                                PullRequestsCatalogFixtures.pullRequestMergeabilityChecks())
                        .values(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("values");
    }
}
