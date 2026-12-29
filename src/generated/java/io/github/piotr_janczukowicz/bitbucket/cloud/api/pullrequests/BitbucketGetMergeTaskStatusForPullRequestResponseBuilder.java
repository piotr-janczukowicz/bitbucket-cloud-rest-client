package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketMergeQueuePullRequest;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequest;

@Generated
public final class BitbucketGetMergeTaskStatusForPullRequestResponseBuilder {

    private BitbucketGetMergeTaskStatusForPullRequestResponseTaskStatus taskStatus;
    private BitbucketGetMergeTaskStatusForPullRequestResponseLinks links;
    private BitbucketPullRequest mergeResult;
    private BitbucketMergeQueuePullRequest queuedPullrequest;

    private BitbucketGetMergeTaskStatusForPullRequestResponseBuilder() {}

    public static BitbucketGetMergeTaskStatusForPullRequestResponseBuilder builder() {
        return new BitbucketGetMergeTaskStatusForPullRequestResponseBuilder();
    }

    public static BitbucketGetMergeTaskStatusForPullRequestResponseBuilder builder(final BitbucketGetMergeTaskStatusForPullRequestResponse from) {
        return new BitbucketGetMergeTaskStatusForPullRequestResponseBuilder()
                .taskStatus(from.taskStatus())
                .links(from.links())
                .mergeResult(from.mergeResult())
                .queuedPullrequest(from.queuedPullrequest());
    }

    public BitbucketGetMergeTaskStatusForPullRequestResponseBuilder taskStatus(final BitbucketGetMergeTaskStatusForPullRequestResponseTaskStatus taskStatus) {
        this.taskStatus = taskStatus;
        return this;
    }

    public BitbucketGetMergeTaskStatusForPullRequestResponseBuilder links(final BitbucketGetMergeTaskStatusForPullRequestResponseLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketGetMergeTaskStatusForPullRequestResponseBuilder mergeResult(final BitbucketPullRequest mergeResult) {
        this.mergeResult = mergeResult;
        return this;
    }

    public BitbucketGetMergeTaskStatusForPullRequestResponseBuilder queuedPullrequest(final BitbucketMergeQueuePullRequest queuedPullrequest) {
        this.queuedPullrequest = queuedPullrequest;
        return this;
    }

    public BitbucketGetMergeTaskStatusForPullRequestResponse build() {
        return new BitbucketGetMergeTaskStatusForPullRequestResponse(taskStatus, links, mergeResult, queuedPullrequest);
    }
}
