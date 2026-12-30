package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineSelector;

@Generated
public final class BitbucketCreateRepositoryPipelineScheduleTargetBuilder {

    private BitbucketCreateRepositoryPipelineScheduleTargetType type;
    private BitbucketPipelineSelector selector;
    private String refName;
    private BitbucketCreateRepositoryPipelineScheduleTargetRefType refType;

    private BitbucketCreateRepositoryPipelineScheduleTargetBuilder() {}

    public static BitbucketCreateRepositoryPipelineScheduleTargetBuilder builder() {
        return new BitbucketCreateRepositoryPipelineScheduleTargetBuilder();
    }

    public static BitbucketCreateRepositoryPipelineScheduleTargetBuilder builder(final BitbucketCreateRepositoryPipelineScheduleTarget from) {
        return new BitbucketCreateRepositoryPipelineScheduleTargetBuilder()
                .type(from.type())
                .selector(from.selector())
                .refName(from.refName())
                .refType(from.refType());
    }

    public BitbucketCreateRepositoryPipelineScheduleTargetBuilder type(final BitbucketCreateRepositoryPipelineScheduleTargetType type) {
        this.type = type;
        return this;
    }

    public BitbucketCreateRepositoryPipelineScheduleTargetBuilder selector(final BitbucketPipelineSelector selector) {
        this.selector = selector;
        return this;
    }

    public BitbucketCreateRepositoryPipelineScheduleTargetBuilder refName(final String refName) {
        this.refName = refName;
        return this;
    }

    public BitbucketCreateRepositoryPipelineScheduleTargetBuilder refType(final BitbucketCreateRepositoryPipelineScheduleTargetRefType refType) {
        this.refType = refType;
        return this;
    }

    public BitbucketCreateRepositoryPipelineScheduleTarget build() {
        return new BitbucketCreateRepositoryPipelineScheduleTarget(type, selector, refName, refType);
    }
}
