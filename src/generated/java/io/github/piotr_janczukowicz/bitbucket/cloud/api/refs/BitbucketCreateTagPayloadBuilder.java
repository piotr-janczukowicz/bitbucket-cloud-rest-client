package io.github.piotr_janczukowicz.bitbucket.cloud.api.refs;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAuthor;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommit;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketTagLinks;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketCreateTagPayloadBuilder {

    private String type;
    private BitbucketTagLinks links;
    private String name;
    private BitbucketCommit target;
    private String message;
    private Instant date;
    private BitbucketAuthor tagger;
    private Map<String, Object> additionalProperties;

    private BitbucketCreateTagPayloadBuilder() {}

    public static BitbucketCreateTagPayloadBuilder builder() {
        return new BitbucketCreateTagPayloadBuilder();
    }

    public static BitbucketCreateTagPayloadBuilder builder(final BitbucketCreateTagPayload from) {
        return new BitbucketCreateTagPayloadBuilder()
                .type(from.type())
                .links(from.links())
                .name(from.name())
                .target(from.target())
                .message(from.message())
                .date(from.date())
                .tagger(from.tagger())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCreateTagPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCreateTagPayloadBuilder links(final BitbucketTagLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCreateTagPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCreateTagPayloadBuilder target(final BitbucketCommit target) {
        this.target = target;
        return this;
    }

    public BitbucketCreateTagPayloadBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public BitbucketCreateTagPayloadBuilder date(final Instant date) {
        this.date = date;
        return this;
    }

    public BitbucketCreateTagPayloadBuilder tagger(final BitbucketAuthor tagger) {
        this.tagger = tagger;
        return this;
    }

    public BitbucketCreateTagPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCreateTagPayload build() {
        return new BitbucketCreateTagPayload(type, links, name, target, message, date, tagger, additionalProperties);
    }
}
