package io.github.piotr_janczukowicz.bitbucket.cloud.api.snippets;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippetFile;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippetScm;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketCreateSnippetPayloadBuilder {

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

    private BitbucketCreateSnippetPayloadBuilder() {}

    public static BitbucketCreateSnippetPayloadBuilder builder() {
        return new BitbucketCreateSnippetPayloadBuilder();
    }

    public static BitbucketCreateSnippetPayloadBuilder builder(final BitbucketCreateSnippetPayload from) {
        return new BitbucketCreateSnippetPayloadBuilder()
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

    public BitbucketCreateSnippetPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCreateSnippetPayloadBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public BitbucketCreateSnippetPayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public BitbucketCreateSnippetPayloadBuilder scm(final BitbucketSnippetScm scm) {
        this.scm = scm;
        return this;
    }

    public BitbucketCreateSnippetPayloadBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketCreateSnippetPayloadBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketCreateSnippetPayloadBuilder owner(final BitbucketAccount owner) {
        this.owner = owner;
        return this;
    }

    public BitbucketCreateSnippetPayloadBuilder creator(final BitbucketAccount creator) {
        this.creator = creator;
        return this;
    }

    public BitbucketCreateSnippetPayloadBuilder isPrivate(final Boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public BitbucketCreateSnippetPayloadBuilder files(final Map<String, BitbucketSnippetFile> files) {
        this.files = files;
        return this;
    }

    public BitbucketCreateSnippetPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCreateSnippetPayload build() {
        return new BitbucketCreateSnippetPayload(type, id, title, scm, createdOn, updatedOn, owner, creator, isPrivate, files, additionalProperties);
    }
}
