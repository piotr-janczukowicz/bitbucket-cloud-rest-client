package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketCustomOnMergeCheckBuilder {

    private BitbucketCustomOnMergeCheckType type;
    private BitbucketCustomOnMergeCheckStatus status;
    private boolean required;
    private boolean blocking;
    private Map<String, Object> check;
    private String uuid;
    private String message;
    private Map<String, Object> additionalProperties;

    private BitbucketCustomOnMergeCheckBuilder() {}

    public static BitbucketCustomOnMergeCheckBuilder builder() {
        return new BitbucketCustomOnMergeCheckBuilder();
    }

    public static BitbucketCustomOnMergeCheckBuilder builder(final BitbucketCustomOnMergeCheck from) {
        return new BitbucketCustomOnMergeCheckBuilder()
                .type(from.type())
                .status(from.status())
                .required(from.required())
                .blocking(from.blocking())
                .check(from.check())
                .uuid(from.uuid())
                .message(from.message())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCustomOnMergeCheckBuilder type(final BitbucketCustomOnMergeCheckType type) {
        this.type = type;
        return this;
    }

    public BitbucketCustomOnMergeCheckBuilder status(final BitbucketCustomOnMergeCheckStatus status) {
        this.status = status;
        return this;
    }

    public BitbucketCustomOnMergeCheckBuilder required(final boolean required) {
        this.required = required;
        return this;
    }

    public BitbucketCustomOnMergeCheckBuilder blocking(final boolean blocking) {
        this.blocking = blocking;
        return this;
    }

    public BitbucketCustomOnMergeCheckBuilder check(final Map<String, Object> check) {
        this.check = check;
        return this;
    }

    public BitbucketCustomOnMergeCheckBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketCustomOnMergeCheckBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public BitbucketCustomOnMergeCheckBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCustomOnMergeCheck build() {
        return new BitbucketCustomOnMergeCheck(type, status, required, blocking, check, uuid, message, additionalProperties);
    }
}
