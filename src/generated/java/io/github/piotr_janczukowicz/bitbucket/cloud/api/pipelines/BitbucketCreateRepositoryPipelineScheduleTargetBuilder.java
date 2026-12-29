package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineSelector;

@Generated
public final class BitbucketCreateRepositoryPipelineScheduleTargetBuilder {

    private BitbucketPipelineSelector selector;
    private String refName;
    private BitbucketCreateRepositoryPipelineScheduleTargetRefType refType;

    private BitbucketCreateRepositoryPipelineScheduleTargetBuilder() {}

    public static BitbucketCreateRepositoryPipelineScheduleTargetBuilder builder() {
        return new BitbucketCreateRepositoryPipelineScheduleTargetBuilder();
    }

    public static BitbucketCreateRepositoryPipelineScheduleTargetBuilder builder(final BitbucketCreateRepositoryPipelineScheduleTarget from) {
        return new BitbucketCreateRepositoryPipelineScheduleTargetBuilder()
                .selector(from.selector())
                .refName(from.refName())
                .refType(from.refType());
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
        return new BitbucketCreateRepositoryPipelineScheduleTarget(selector, refName, refType);
    }
}
