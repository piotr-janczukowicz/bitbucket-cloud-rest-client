package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketDefaultReviewerAndTypeBuilder {

    private String type;
    private String reviewerType;
    private BitbucketUser user;
    private Map<String, Object> additionalProperties;

    private BitbucketDefaultReviewerAndTypeBuilder() {}

    public static BitbucketDefaultReviewerAndTypeBuilder builder() {
        return new BitbucketDefaultReviewerAndTypeBuilder();
    }

    public static BitbucketDefaultReviewerAndTypeBuilder builder(final BitbucketDefaultReviewerAndType from) {
        return new BitbucketDefaultReviewerAndTypeBuilder()
                .type(from.type())
                .reviewerType(from.reviewerType())
                .user(from.user())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketDefaultReviewerAndTypeBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketDefaultReviewerAndTypeBuilder reviewerType(final String reviewerType) {
        this.reviewerType = reviewerType;
        return this;
    }

    public BitbucketDefaultReviewerAndTypeBuilder user(final BitbucketUser user) {
        this.user = user;
        return this;
    }

    public BitbucketDefaultReviewerAndTypeBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketDefaultReviewerAndType build() {
        return new BitbucketDefaultReviewerAndType(type, reviewerType, user, additionalProperties);
    }
}
