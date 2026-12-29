package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPullRequestStateCheckBuilder {

    private BitbucketPullRequestStateCheckType type;
    private BitbucketPullRequestStateCheckStatus status;
    private boolean required;
    private boolean blocking;
    private BitbucketPullRequestStateCheckState state;
    private Map<String, Object> additionalProperties;

    private BitbucketPullRequestStateCheckBuilder() {}

    public static BitbucketPullRequestStateCheckBuilder builder() {
        return new BitbucketPullRequestStateCheckBuilder();
    }

    public static BitbucketPullRequestStateCheckBuilder builder(final BitbucketPullRequestStateCheck from) {
        return new BitbucketPullRequestStateCheckBuilder()
                .type(from.type())
                .status(from.status())
                .required(from.required())
                .blocking(from.blocking())
                .state(from.state())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPullRequestStateCheckBuilder type(final BitbucketPullRequestStateCheckType type) {
        this.type = type;
        return this;
    }

    public BitbucketPullRequestStateCheckBuilder status(final BitbucketPullRequestStateCheckStatus status) {
        this.status = status;
        return this;
    }

    public BitbucketPullRequestStateCheckBuilder required(final boolean required) {
        this.required = required;
        return this;
    }

    public BitbucketPullRequestStateCheckBuilder blocking(final boolean blocking) {
        this.blocking = blocking;
        return this;
    }

    public BitbucketPullRequestStateCheckBuilder state(final BitbucketPullRequestStateCheckState state) {
        this.state = state;
        return this;
    }

    public BitbucketPullRequestStateCheckBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPullRequestStateCheck build() {
        return new BitbucketPullRequestStateCheck(type, status, required, blocking, state, additionalProperties);
    }
}
