package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPipelineRefTargetBuilder {

    private String type;
    private BitbucketPipelineRefTargetRefType refType;
    private String refName;
    private BitbucketCommit commit;
    private BitbucketPipelineSelector selector;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineRefTargetBuilder() {}

    public static BitbucketPipelineRefTargetBuilder builder() {
        return new BitbucketPipelineRefTargetBuilder();
    }

    public static BitbucketPipelineRefTargetBuilder builder(final BitbucketPipelineRefTarget from) {
        return new BitbucketPipelineRefTargetBuilder()
                .type(from.type())
                .refType(from.refType())
                .refName(from.refName())
                .commit(from.commit())
                .selector(from.selector())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineRefTargetBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineRefTargetBuilder refType(final BitbucketPipelineRefTargetRefType refType) {
        this.refType = refType;
        return this;
    }

    public BitbucketPipelineRefTargetBuilder refName(final String refName) {
        this.refName = refName;
        return this;
    }

    public BitbucketPipelineRefTargetBuilder commit(final BitbucketCommit commit) {
        this.commit = commit;
        return this;
    }

    public BitbucketPipelineRefTargetBuilder selector(final BitbucketPipelineSelector selector) {
        this.selector = selector;
        return this;
    }

    public BitbucketPipelineRefTargetBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineRefTarget build() {
        return new BitbucketPipelineRefTarget(type, refType, refName, commit, selector, additionalProperties);
    }
}
