package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPipelinePullRequestTargetBuilder {

    private String type;
    private String source;
    private String destination;
    private BitbucketCommit destinationCommit;
    private BitbucketCommit commit;
    private BitbucketPullRequest pullrequest;
    private BitbucketPipelineSelector selector;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelinePullRequestTargetBuilder() {}

    public static BitbucketPipelinePullRequestTargetBuilder builder() {
        return new BitbucketPipelinePullRequestTargetBuilder();
    }

    public static BitbucketPipelinePullRequestTargetBuilder builder(final BitbucketPipelinePullRequestTarget from) {
        return new BitbucketPipelinePullRequestTargetBuilder()
                .type(from.type())
                .source(from.source())
                .destination(from.destination())
                .destinationCommit(from.destinationCommit())
                .commit(from.commit())
                .pullrequest(from.pullrequest())
                .selector(from.selector())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelinePullRequestTargetBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelinePullRequestTargetBuilder source(final String source) {
        this.source = source;
        return this;
    }

    public BitbucketPipelinePullRequestTargetBuilder destination(final String destination) {
        this.destination = destination;
        return this;
    }

    public BitbucketPipelinePullRequestTargetBuilder destinationCommit(final BitbucketCommit destinationCommit) {
        this.destinationCommit = destinationCommit;
        return this;
    }

    public BitbucketPipelinePullRequestTargetBuilder commit(final BitbucketCommit commit) {
        this.commit = commit;
        return this;
    }

    public BitbucketPipelinePullRequestTargetBuilder pullrequest(final BitbucketPullRequest pullrequest) {
        this.pullrequest = pullrequest;
        return this;
    }

    public BitbucketPipelinePullRequestTargetBuilder selector(final BitbucketPipelineSelector selector) {
        this.selector = selector;
        return this;
    }

    public BitbucketPipelinePullRequestTargetBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelinePullRequestTarget build() {
        return new BitbucketPipelinePullRequestTarget(type, source, destination, destinationCommit, commit, pullrequest, selector, additionalProperties);
    }
}
