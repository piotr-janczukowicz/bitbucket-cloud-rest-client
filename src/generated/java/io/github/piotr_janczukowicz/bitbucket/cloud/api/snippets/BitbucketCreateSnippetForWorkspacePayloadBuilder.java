package io.github.piotr_janczukowicz.bitbucket.cloud.api.snippets;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippetFile;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippetScm;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketCreateSnippetForWorkspacePayloadBuilder {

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

    private BitbucketCreateSnippetForWorkspacePayloadBuilder() {}

    public static BitbucketCreateSnippetForWorkspacePayloadBuilder builder() {
        return new BitbucketCreateSnippetForWorkspacePayloadBuilder();
    }

    public static BitbucketCreateSnippetForWorkspacePayloadBuilder builder(final BitbucketCreateSnippetForWorkspacePayload from) {
        return new BitbucketCreateSnippetForWorkspacePayloadBuilder()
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

    public BitbucketCreateSnippetForWorkspacePayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCreateSnippetForWorkspacePayloadBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public BitbucketCreateSnippetForWorkspacePayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public BitbucketCreateSnippetForWorkspacePayloadBuilder scm(final BitbucketSnippetScm scm) {
        this.scm = scm;
        return this;
    }

    public BitbucketCreateSnippetForWorkspacePayloadBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketCreateSnippetForWorkspacePayloadBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketCreateSnippetForWorkspacePayloadBuilder owner(final BitbucketAccount owner) {
        this.owner = owner;
        return this;
    }

    public BitbucketCreateSnippetForWorkspacePayloadBuilder creator(final BitbucketAccount creator) {
        this.creator = creator;
        return this;
    }

    public BitbucketCreateSnippetForWorkspacePayloadBuilder isPrivate(final Boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public BitbucketCreateSnippetForWorkspacePayloadBuilder files(final Map<String, BitbucketSnippetFile> files) {
        this.files = files;
        return this;
    }

    public BitbucketCreateSnippetForWorkspacePayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCreateSnippetForWorkspacePayload build() {
        return new BitbucketCreateSnippetForWorkspacePayload(type, id, title, scm, createdOn, updatedOn, owner, creator, isPrivate, files, additionalProperties);
    }
}
