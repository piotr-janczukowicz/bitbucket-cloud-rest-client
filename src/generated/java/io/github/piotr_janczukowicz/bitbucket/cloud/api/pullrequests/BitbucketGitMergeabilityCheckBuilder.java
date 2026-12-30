package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketGitMergeabilityCheckBuilder {

    private BitbucketGitMergeabilityCheckType type;
    private BitbucketGitMergeabilityCheckStatus status;
    private boolean required;
    private boolean blocking;
    private BitbucketGitMergeabilityCheckReason reason;
    private Map<String, Object> links;
    private Map<String, Object> additionalProperties;

    private BitbucketGitMergeabilityCheckBuilder() {}

    public static BitbucketGitMergeabilityCheckBuilder builder() {
        return new BitbucketGitMergeabilityCheckBuilder();
    }

    public static BitbucketGitMergeabilityCheckBuilder builder(final BitbucketGitMergeabilityCheck from) {
        return new BitbucketGitMergeabilityCheckBuilder()
                .type(from.type())
                .status(from.status())
                .required(from.required())
                .blocking(from.blocking())
                .reason(from.reason())
                .links(from.links())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketGitMergeabilityCheckBuilder type(final BitbucketGitMergeabilityCheckType type) {
        this.type = type;
        return this;
    }

    public BitbucketGitMergeabilityCheckBuilder status(final BitbucketGitMergeabilityCheckStatus status) {
        this.status = status;
        return this;
    }

    public BitbucketGitMergeabilityCheckBuilder required(final boolean required) {
        this.required = required;
        return this;
    }

    public BitbucketGitMergeabilityCheckBuilder blocking(final boolean blocking) {
        this.blocking = blocking;
        return this;
    }

    public BitbucketGitMergeabilityCheckBuilder reason(final BitbucketGitMergeabilityCheckReason reason) {
        this.reason = reason;
        return this;
    }

    public BitbucketGitMergeabilityCheckBuilder links(final Map<String, Object> links) {
        this.links = links;
        return this;
    }

    public BitbucketGitMergeabilityCheckBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketGitMergeabilityCheck build() {
        return new BitbucketGitMergeabilityCheck(type, status, required, blocking, reason, links, additionalProperties);
    }
}
