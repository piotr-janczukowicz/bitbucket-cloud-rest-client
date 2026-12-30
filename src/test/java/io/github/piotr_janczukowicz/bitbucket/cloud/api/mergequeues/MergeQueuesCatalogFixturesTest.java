package io.github.piotr_janczukowicz.bitbucket.cloud.api.mergequeues;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class MergeQueuesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenListMergeQueuePullRequestsFilterIsCopied() {
        final BitbucketListMergeQueuePullRequestsFilter fixture =
                MergeQueuesCatalogFixtures.listMergeQueuePullRequestsFilter();

        assertThat(BitbucketListMergeQueuePullRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListMergeQueuesFilterIsCopied() {
        final BitbucketListMergeQueuesFilter fixture = MergeQueuesCatalogFixtures.listMergeQueuesFilter();

        assertThat(BitbucketListMergeQueuesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedMergeQueuePullRequestsIsCopied() {
        final BitbucketPaginatedMergeQueuePullRequests fixture =
                MergeQueuesCatalogFixtures.paginatedMergeQueuePullRequests();

        assertThat(BitbucketPaginatedMergeQueuePullRequestsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedMergeQueuesIsCopied() {
        final BitbucketPaginatedMergeQueues fixture = MergeQueuesCatalogFixtures.paginatedMergeQueues();

        assertThat(BitbucketPaginatedMergeQueuesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
