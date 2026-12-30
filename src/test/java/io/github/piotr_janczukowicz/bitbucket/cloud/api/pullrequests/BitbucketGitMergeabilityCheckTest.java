package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketGitMergeabilityCheckTest {

    @Test
    void constructor_shouldRefuseNull_whenTypeIsNull() {
        final BitbucketGitMergeabilityCheckBuilder builder = BitbucketGitMergeabilityCheckBuilder.builder(
                        PullRequestsCatalogFixtures.gitMergeabilityCheck())
                .type(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("type");
    }

    @Test
    void constructor_shouldRefuseNull_whenStatusIsNull() {
        final BitbucketGitMergeabilityCheckBuilder builder = BitbucketGitMergeabilityCheckBuilder.builder(
                        PullRequestsCatalogFixtures.gitMergeabilityCheck())
                .status(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("status");
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketGitMergeabilityCheck value = BitbucketGitMergeabilityCheckBuilder.builder(
                        PullRequestsCatalogFixtures.gitMergeabilityCheck())
                .additionalProperties(null)
                .build();

        assertThat(value.additionalProperties()).isEmpty();
    }
}
