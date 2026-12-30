package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketCommitterBuilder {

    private String type;
    private String raw;
    private BitbucketAccount user;
    private Map<String, Object> additionalProperties;

    private BitbucketCommitterBuilder() {}

    public static BitbucketCommitterBuilder builder() {
        return new BitbucketCommitterBuilder();
    }

    public static BitbucketCommitterBuilder builder(final BitbucketCommitter from) {
        return new BitbucketCommitterBuilder()
                .type(from.type())
                .raw(from.raw())
                .user(from.user())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCommitterBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCommitterBuilder raw(final String raw) {
        this.raw = raw;
        return this;
    }

    public BitbucketCommitterBuilder user(final BitbucketAccount user) {
        this.user = user;
        return this;
    }

    public BitbucketCommitterBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCommitter build() {
        return new BitbucketCommitter(type, raw, user, additionalProperties);
    }
}
