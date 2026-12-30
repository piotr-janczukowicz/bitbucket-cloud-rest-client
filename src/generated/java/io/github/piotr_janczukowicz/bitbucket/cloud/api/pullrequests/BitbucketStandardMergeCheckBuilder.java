package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketStandardMergeCheckBuilder {

    private BitbucketStandardMergeCheckType type;
    private BitbucketStandardMergeCheckStatus status;
    private boolean required;
    private boolean blocking;
    private Map<String, Object> check;
    private Map<String, Object> requirement;
    private Map<String, Object> observed;
    private Map<String, Object> additionalProperties;

    private BitbucketStandardMergeCheckBuilder() {}

    public static BitbucketStandardMergeCheckBuilder builder() {
        return new BitbucketStandardMergeCheckBuilder();
    }

    public static BitbucketStandardMergeCheckBuilder builder(final BitbucketStandardMergeCheck from) {
        return new BitbucketStandardMergeCheckBuilder()
                .type(from.type())
                .status(from.status())
                .required(from.required())
                .blocking(from.blocking())
                .check(from.check())
                .requirement(from.requirement())
                .observed(from.observed())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketStandardMergeCheckBuilder type(final BitbucketStandardMergeCheckType type) {
        this.type = type;
        return this;
    }

    public BitbucketStandardMergeCheckBuilder status(final BitbucketStandardMergeCheckStatus status) {
        this.status = status;
        return this;
    }

    public BitbucketStandardMergeCheckBuilder required(final boolean required) {
        this.required = required;
        return this;
    }

    public BitbucketStandardMergeCheckBuilder blocking(final boolean blocking) {
        this.blocking = blocking;
        return this;
    }

    public BitbucketStandardMergeCheckBuilder check(final Map<String, Object> check) {
        this.check = check;
        return this;
    }

    public BitbucketStandardMergeCheckBuilder requirement(final Map<String, Object> requirement) {
        this.requirement = requirement;
        return this;
    }

    public BitbucketStandardMergeCheckBuilder observed(final Map<String, Object> observed) {
        this.observed = observed;
        return this;
    }

    public BitbucketStandardMergeCheckBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketStandardMergeCheck build() {
        return new BitbucketStandardMergeCheck(type, status, required, blocking, check, requirement, observed, additionalProperties);
    }
}
