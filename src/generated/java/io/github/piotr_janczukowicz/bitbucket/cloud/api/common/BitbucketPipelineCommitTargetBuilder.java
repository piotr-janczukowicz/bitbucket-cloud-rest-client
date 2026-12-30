package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPipelineCommitTargetBuilder {

    private String type;
    private BitbucketCommit commit;
    private BitbucketPipelineSelector selector;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineCommitTargetBuilder() {}

    public static BitbucketPipelineCommitTargetBuilder builder() {
        return new BitbucketPipelineCommitTargetBuilder();
    }

    public static BitbucketPipelineCommitTargetBuilder builder(final BitbucketPipelineCommitTarget from) {
        return new BitbucketPipelineCommitTargetBuilder()
                .type(from.type())
                .commit(from.commit())
                .selector(from.selector())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineCommitTargetBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineCommitTargetBuilder commit(final BitbucketCommit commit) {
        this.commit = commit;
        return this;
    }

    public BitbucketPipelineCommitTargetBuilder selector(final BitbucketPipelineSelector selector) {
        this.selector = selector;
        return this;
    }

    public BitbucketPipelineCommitTargetBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineCommitTarget build() {
        return new BitbucketPipelineCommitTarget(type, commit, selector, additionalProperties);
    }
}
