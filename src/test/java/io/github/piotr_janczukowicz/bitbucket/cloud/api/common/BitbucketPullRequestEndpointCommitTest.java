package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPullRequestEndpointCommitTest {

    @Test
    void constructor_shouldRefuse_whenHashDoesNotMatchThePattern() {
        final BitbucketPullRequestEndpointCommitBuilder builder = BitbucketPullRequestEndpointCommitBuilder.builder(
                        CommonCatalogFixtures.pullRequestEndpointCommit())
                .hash("x");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("hash");
    }
}
