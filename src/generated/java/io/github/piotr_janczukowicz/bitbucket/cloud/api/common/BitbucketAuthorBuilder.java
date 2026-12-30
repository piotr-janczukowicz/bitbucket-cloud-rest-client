package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketAuthorBuilder {

    private String type;
    private String raw;
    private BitbucketAccount user;
    private Map<String, Object> additionalProperties;

    private BitbucketAuthorBuilder() {}

    public static BitbucketAuthorBuilder builder() {
        return new BitbucketAuthorBuilder();
    }

    public static BitbucketAuthorBuilder builder(final BitbucketAuthor from) {
        return new BitbucketAuthorBuilder()
                .type(from.type())
                .raw(from.raw())
                .user(from.user())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketAuthorBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketAuthorBuilder raw(final String raw) {
        this.raw = raw;
        return this;
    }

    public BitbucketAuthorBuilder user(final BitbucketAccount user) {
        this.user = user;
        return this;
    }

    public BitbucketAuthorBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketAuthor build() {
        return new BitbucketAuthor(type, raw, user, additionalProperties);
    }
}
