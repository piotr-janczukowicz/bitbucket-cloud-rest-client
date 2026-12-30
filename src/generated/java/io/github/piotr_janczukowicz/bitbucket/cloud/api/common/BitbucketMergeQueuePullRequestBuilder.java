package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class BitbucketMergeQueuePullRequestBuilder {

    private BitbucketMergeQueuePullRequestType type;
    private BitbucketMergeQueuePullRequestStatus status;
    private Integer rank;
    private Instant queuedOn;
    private Instant lastActivityOn;
    private BitbucketMergeQueueReference mergeQueue;
    private BitbucketPipeline pipeline;
    private BitbucketPullRequest pullrequest;

    private BitbucketMergeQueuePullRequestBuilder() {}

    public static BitbucketMergeQueuePullRequestBuilder builder() {
        return new BitbucketMergeQueuePullRequestBuilder();
    }

    public static BitbucketMergeQueuePullRequestBuilder builder(final BitbucketMergeQueuePullRequest from) {
        return new BitbucketMergeQueuePullRequestBuilder()
                .type(from.type())
                .status(from.status())
                .rank(from.rank())
                .queuedOn(from.queuedOn())
                .lastActivityOn(from.lastActivityOn())
                .mergeQueue(from.mergeQueue())
                .pipeline(from.pipeline())
                .pullrequest(from.pullrequest());
    }

    public BitbucketMergeQueuePullRequestBuilder type(final BitbucketMergeQueuePullRequestType type) {
        this.type = type;
        return this;
    }

    public BitbucketMergeQueuePullRequestBuilder status(final BitbucketMergeQueuePullRequestStatus status) {
        this.status = status;
        return this;
    }

    public BitbucketMergeQueuePullRequestBuilder rank(final Integer rank) {
        this.rank = rank;
        return this;
    }

    public BitbucketMergeQueuePullRequestBuilder queuedOn(final Instant queuedOn) {
        this.queuedOn = queuedOn;
        return this;
    }

    public BitbucketMergeQueuePullRequestBuilder lastActivityOn(final Instant lastActivityOn) {
        this.lastActivityOn = lastActivityOn;
        return this;
    }

    public BitbucketMergeQueuePullRequestBuilder mergeQueue(final BitbucketMergeQueueReference mergeQueue) {
        this.mergeQueue = mergeQueue;
        return this;
    }

    public BitbucketMergeQueuePullRequestBuilder pipeline(final BitbucketPipeline pipeline) {
        this.pipeline = pipeline;
        return this;
    }

    public BitbucketMergeQueuePullRequestBuilder pullrequest(final BitbucketPullRequest pullrequest) {
        this.pullrequest = pullrequest;
        return this;
    }

    public BitbucketMergeQueuePullRequest build() {
        return new BitbucketMergeQueuePullRequest(type, status, rank, queuedOn, lastActivityOn, mergeQueue, pipeline, pullrequest);
    }
}
