package io.github.piotr_janczukowicz.bitbucket.cloud.api.mergequeues;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketMergeQueuePullRequest;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketPaginatedMergeQueuePullRequests(
        @Nullable Integer page,
        @Nullable Integer size,
        @Nullable Integer pagelen,
        @Nullable List<BitbucketMergeQueuePullRequest> values,
        @Nullable String next) {}
