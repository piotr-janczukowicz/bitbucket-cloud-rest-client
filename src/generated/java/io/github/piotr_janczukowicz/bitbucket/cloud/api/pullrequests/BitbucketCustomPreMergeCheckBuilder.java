package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketCustomPreMergeCheckBuilder {

    private BitbucketCustomPreMergeCheckType type;
    private BitbucketCustomPreMergeCheckStatus status;
    private boolean required;
    private boolean blocking;
    private Map<String, Object> check;
    private String uuid;
    private String message;
    private Map<String, Object> additionalProperties;

    private BitbucketCustomPreMergeCheckBuilder() {}

    public static BitbucketCustomPreMergeCheckBuilder builder() {
        return new BitbucketCustomPreMergeCheckBuilder();
    }

    public static BitbucketCustomPreMergeCheckBuilder builder(final BitbucketCustomPreMergeCheck from) {
        return new BitbucketCustomPreMergeCheckBuilder()
                .type(from.type())
                .status(from.status())
                .required(from.required())
                .blocking(from.blocking())
                .check(from.check())
                .uuid(from.uuid())
                .message(from.message())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCustomPreMergeCheckBuilder type(final BitbucketCustomPreMergeCheckType type) {
        this.type = type;
        return this;
    }

    public BitbucketCustomPreMergeCheckBuilder status(final BitbucketCustomPreMergeCheckStatus status) {
        this.status = status;
        return this;
    }

    public BitbucketCustomPreMergeCheckBuilder required(final boolean required) {
        this.required = required;
        return this;
    }

    public BitbucketCustomPreMergeCheckBuilder blocking(final boolean blocking) {
        this.blocking = blocking;
        return this;
    }

    public BitbucketCustomPreMergeCheckBuilder check(final Map<String, Object> check) {
        this.check = check;
        return this;
    }

    public BitbucketCustomPreMergeCheckBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketCustomPreMergeCheckBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public BitbucketCustomPreMergeCheckBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCustomPreMergeCheck build() {
        return new BitbucketCustomPreMergeCheck(type, status, required, blocking, check, uuid, message, additionalProperties);
    }
}
