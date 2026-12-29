package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPullRequestMergeCommitTest {

    @Test
    void constructor_shouldRefuse_whenHashDoesNotMatchThePattern() {
        final BitbucketPullRequestMergeCommitBuilder builder = BitbucketPullRequestMergeCommitBuilder.builder(
                        CommonCatalogFixtures.pullRequestMergeCommit())
                .hash("x");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("hash");
    }
}
