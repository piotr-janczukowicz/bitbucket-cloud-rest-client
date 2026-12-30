package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketMergeQueuePullRequest;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequest;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketGetMergeTaskStatusForPullRequestResponse(
        @Nullable BitbucketGetMergeTaskStatusForPullRequestResponseTaskStatus taskStatus,
        @Nullable BitbucketGetMergeTaskStatusForPullRequestResponseLinks links,
        @Nullable BitbucketPullRequest mergeResult,
        @Nullable BitbucketMergeQueuePullRequest queuedPullrequest) {}
