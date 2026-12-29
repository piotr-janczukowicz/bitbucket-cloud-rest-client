package io.github.piotr_janczukowicz.bitbucket.cloud.api.mergequeues;

import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.CommonCatalogFixtures;
import java.util.List;

public final class MergeQueuesCatalogFixtures {

    private MergeQueuesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static BitbucketListMergeQueuePullRequestsFilter listMergeQueuePullRequestsFilter() {
        return BitbucketListMergeQueuePullRequestsFilterBuilder.builder()
                .page(1)
                .build();
    }

    public static BitbucketListMergeQueuesFilter listMergeQueuesFilter() {
        return BitbucketListMergeQueuesFilterBuilder.builder()
                .targetBranch("target_branch")
                .page(1)
                .build();
    }

    public static BitbucketPaginatedMergeQueuePullRequests paginatedMergeQueuePullRequests() {
        return BitbucketPaginatedMergeQueuePullRequestsBuilder.builder()
                .page(1)
                .size(1)
                .pagelen(1)
                .values(List.of(CommonCatalogFixtures.mergeQueuePullRequest()))
                .next("next")
                .build();
    }

    public static BitbucketPaginatedMergeQueues paginatedMergeQueues() {
        return BitbucketPaginatedMergeQueuesBuilder.builder()
                .page(1)
                .size(1)
                .pagelen(1)
                .values(List.of(CommonCatalogFixtures.mergeQueue()))
                .next("next")
                .build();
    }
}
