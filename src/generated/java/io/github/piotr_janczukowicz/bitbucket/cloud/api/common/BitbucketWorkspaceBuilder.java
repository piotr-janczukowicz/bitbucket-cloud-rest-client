package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketWorkspaceBuilder {

    private String type;
    private BitbucketWorkspaceLinks links;
    private String uuid;
    private String name;
    private String slug;
    private Boolean isPrivate;
    private Boolean isPersonal;
    private Boolean enforcedSignedCommits;
    private Boolean isPrivacyEnforced;
    private BitbucketWorkspaceForkingMode forkingMode;
    private Instant createdOn;
    private Instant updatedOn;
    private Map<String, Object> additionalProperties;

    private BitbucketWorkspaceBuilder() {}

    public static BitbucketWorkspaceBuilder builder() {
        return new BitbucketWorkspaceBuilder();
    }

    public static BitbucketWorkspaceBuilder builder(final BitbucketWorkspace from) {
        return new BitbucketWorkspaceBuilder()
                .type(from.type())
                .links(from.links())
                .uuid(from.uuid())
                .name(from.name())
                .slug(from.slug())
                .isPrivate(from.isPrivate())
                .isPersonal(from.isPersonal())
                .enforcedSignedCommits(from.enforcedSignedCommits())
                .isPrivacyEnforced(from.isPrivacyEnforced())
                .forkingMode(from.forkingMode())
                .createdOn(from.createdOn())
                .updatedOn(from.updatedOn())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketWorkspaceBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketWorkspaceBuilder links(final BitbucketWorkspaceLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketWorkspaceBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketWorkspaceBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketWorkspaceBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public BitbucketWorkspaceBuilder isPrivate(final Boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public BitbucketWorkspaceBuilder isPersonal(final Boolean isPersonal) {
        this.isPersonal = isPersonal;
        return this;
    }

    public BitbucketWorkspaceBuilder enforcedSignedCommits(final Boolean enforcedSignedCommits) {
        this.enforcedSignedCommits = enforcedSignedCommits;
        return this;
    }

    public BitbucketWorkspaceBuilder isPrivacyEnforced(final Boolean isPrivacyEnforced) {
        this.isPrivacyEnforced = isPrivacyEnforced;
        return this;
    }

    public BitbucketWorkspaceBuilder forkingMode(final BitbucketWorkspaceForkingMode forkingMode) {
        this.forkingMode = forkingMode;
        return this;
    }

    public BitbucketWorkspaceBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketWorkspaceBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketWorkspaceBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketWorkspace build() {
        return new BitbucketWorkspace(type, links, uuid, name, slug, isPrivate, isPersonal, enforcedSignedCommits, isPrivacyEnforced, forkingMode, createdOn, updatedOn, additionalProperties);
    }
}
