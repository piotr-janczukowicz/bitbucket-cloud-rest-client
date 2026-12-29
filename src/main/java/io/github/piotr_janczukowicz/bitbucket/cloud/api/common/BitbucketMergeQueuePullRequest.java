package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketMergeQueuePullRequest(
        @Nullable BitbucketMergeQueuePullRequestType type,
        @Nullable BitbucketMergeQueuePullRequestStatus status,
        @Nullable Integer rank,
        @Nullable Instant queuedOn,
        @Nullable Instant lastActivityOn,
        @Nullable BitbucketMergeQueueReference mergeQueue,
        @Nullable BitbucketPipeline pipeline,
        @Nullable BitbucketPullRequest pullrequest) {}
