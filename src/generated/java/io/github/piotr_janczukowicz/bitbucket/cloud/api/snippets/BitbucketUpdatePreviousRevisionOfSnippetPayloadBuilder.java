package io.github.piotr_janczukowicz.bitbucket.cloud.api.snippets;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippetFile;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippetScm;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketUpdatePreviousRevisionOfSnippetPayloadBuilder {

    private String type;
    private String id;
    private String title;
    private BitbucketSnippetScm scm;
    private Instant createdOn;
    private Instant updatedOn;
    private BitbucketAccount owner;
    private BitbucketAccount creator;
    private Boolean isPrivate;
    private Map<String, BitbucketSnippetFile> files;
    private Map<String, Object> additionalProperties;

    private BitbucketUpdatePreviousRevisionOfSnippetPayloadBuilder() {}

    public static BitbucketUpdatePreviousRevisionOfSnippetPayloadBuilder builder() {
        return new BitbucketUpdatePreviousRevisionOfSnippetPayloadBuilder();
    }

    public static BitbucketUpdatePreviousRevisionOfSnippetPayloadBuilder builder(final BitbucketUpdatePreviousRevisionOfSnippetPayload from) {
        return new BitbucketUpdatePreviousRevisionOfSnippetPayloadBuilder()
                .type(from.type())
                .id(from.id())
                .title(from.title())
                .scm(from.scm())
                .createdOn(from.createdOn())
                .updatedOn(from.updatedOn())
                .owner(from.owner())
                .creator(from.creator())
                .isPrivate(from.isPrivate())
                .files(from.files())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketUpdatePreviousRevisionOfSnippetPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketUpdatePreviousRevisionOfSnippetPayloadBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public BitbucketUpdatePreviousRevisionOfSnippetPayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public BitbucketUpdatePreviousRevisionOfSnippetPayloadBuilder scm(final BitbucketSnippetScm scm) {
        this.scm = scm;
        return this;
    }

    public BitbucketUpdatePreviousRevisionOfSnippetPayloadBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketUpdatePreviousRevisionOfSnippetPayloadBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketUpdatePreviousRevisionOfSnippetPayloadBuilder owner(final BitbucketAccount owner) {
        this.owner = owner;
        return this;
    }

    public BitbucketUpdatePreviousRevisionOfSnippetPayloadBuilder creator(final BitbucketAccount creator) {
        this.creator = creator;
        return this;
    }

    public BitbucketUpdatePreviousRevisionOfSnippetPayloadBuilder isPrivate(final Boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public BitbucketUpdatePreviousRevisionOfSnippetPayloadBuilder files(final Map<String, BitbucketSnippetFile> files) {
        this.files = files;
        return this;
    }

    public BitbucketUpdatePreviousRevisionOfSnippetPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketUpdatePreviousRevisionOfSnippetPayload build() {
        return new BitbucketUpdatePreviousRevisionOfSnippetPayload(type, id, title, scm, createdOn, updatedOn, owner, creator, isPrivate, files, additionalProperties);
    }
}
