package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketSnippetBuilder {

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

    private BitbucketSnippetBuilder() {}

    public static BitbucketSnippetBuilder builder() {
        return new BitbucketSnippetBuilder();
    }

    public static BitbucketSnippetBuilder builder(final BitbucketSnippet from) {
        return new BitbucketSnippetBuilder()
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

    public BitbucketSnippetBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketSnippetBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public BitbucketSnippetBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public BitbucketSnippetBuilder scm(final BitbucketSnippetScm scm) {
        this.scm = scm;
        return this;
    }

    public BitbucketSnippetBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketSnippetBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketSnippetBuilder owner(final BitbucketAccount owner) {
        this.owner = owner;
        return this;
    }

    public BitbucketSnippetBuilder creator(final BitbucketAccount creator) {
        this.creator = creator;
        return this;
    }

    public BitbucketSnippetBuilder isPrivate(final Boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public BitbucketSnippetBuilder files(final Map<String, BitbucketSnippetFile> files) {
        this.files = files;
        return this;
    }

    public BitbucketSnippetBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketSnippet build() {
        return new BitbucketSnippet(type, id, title, scm, createdOn, updatedOn, owner, creator, isPrivate, files, additionalProperties);
    }
}
