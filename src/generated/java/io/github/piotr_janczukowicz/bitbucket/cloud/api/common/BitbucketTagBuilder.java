package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketTagBuilder {

    private String type;
    private BitbucketTagLinks links;
    private String name;
    private BitbucketCommit target;
    private String message;
    private Instant date;
    private BitbucketAuthor tagger;
    private Map<String, Object> additionalProperties;

    private BitbucketTagBuilder() {}

    public static BitbucketTagBuilder builder() {
        return new BitbucketTagBuilder();
    }

    public static BitbucketTagBuilder builder(final BitbucketTag from) {
        return new BitbucketTagBuilder()
                .type(from.type())
                .links(from.links())
                .name(from.name())
                .target(from.target())
                .message(from.message())
                .date(from.date())
                .tagger(from.tagger())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketTagBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketTagBuilder links(final BitbucketTagLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketTagBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketTagBuilder target(final BitbucketCommit target) {
        this.target = target;
        return this;
    }

    public BitbucketTagBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public BitbucketTagBuilder date(final Instant date) {
        this.date = date;
        return this;
    }

    public BitbucketTagBuilder tagger(final BitbucketAuthor tagger) {
        this.tagger = tagger;
        return this;
    }

    public BitbucketTagBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketTag build() {
        return new BitbucketTag(type, links, name, target, message, date, tagger, additionalProperties);
    }
}
