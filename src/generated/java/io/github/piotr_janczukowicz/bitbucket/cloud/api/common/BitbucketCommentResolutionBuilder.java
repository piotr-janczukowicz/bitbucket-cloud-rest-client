package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketCommentResolutionBuilder {

    private String type;
    private BitbucketAccount user;
    private Instant createdOn;
    private Map<String, Object> additionalProperties;

    private BitbucketCommentResolutionBuilder() {}

    public static BitbucketCommentResolutionBuilder builder() {
        return new BitbucketCommentResolutionBuilder();
    }

    public static BitbucketCommentResolutionBuilder builder(final BitbucketCommentResolution from) {
        return new BitbucketCommentResolutionBuilder()
                .type(from.type())
                .user(from.user())
                .createdOn(from.createdOn())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCommentResolutionBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCommentResolutionBuilder user(final BitbucketAccount user) {
        this.user = user;
        return this;
    }

    public BitbucketCommentResolutionBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketCommentResolutionBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCommentResolution build() {
        return new BitbucketCommentResolution(type, user, createdOn, additionalProperties);
    }
}
