package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketProjectBuilder {

    private String type;
    private BitbucketProjectLinks links;
    private String uuid;
    private String key;
    private BitbucketTeam owner;
    private String name;
    private String description;
    private Boolean isPrivate;
    private Instant createdOn;
    private Instant updatedOn;
    private Boolean hasPubliclyVisibleRepos;
    private Boolean enforcedSignedCommits;
    private Map<String, Object> additionalProperties;

    private BitbucketProjectBuilder() {}

    public static BitbucketProjectBuilder builder() {
        return new BitbucketProjectBuilder();
    }

    public static BitbucketProjectBuilder builder(final BitbucketProject from) {
        return new BitbucketProjectBuilder()
                .type(from.type())
                .links(from.links())
                .uuid(from.uuid())
                .key(from.key())
                .owner(from.owner())
                .name(from.name())
                .description(from.description())
                .isPrivate(from.isPrivate())
                .createdOn(from.createdOn())
                .updatedOn(from.updatedOn())
                .hasPubliclyVisibleRepos(from.hasPubliclyVisibleRepos())
                .enforcedSignedCommits(from.enforcedSignedCommits())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketProjectBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketProjectBuilder links(final BitbucketProjectLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketProjectBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketProjectBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public BitbucketProjectBuilder owner(final BitbucketTeam owner) {
        this.owner = owner;
        return this;
    }

    public BitbucketProjectBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketProjectBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public BitbucketProjectBuilder isPrivate(final Boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public BitbucketProjectBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketProjectBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketProjectBuilder hasPubliclyVisibleRepos(final Boolean hasPubliclyVisibleRepos) {
        this.hasPubliclyVisibleRepos = hasPubliclyVisibleRepos;
        return this;
    }

    public BitbucketProjectBuilder enforcedSignedCommits(final Boolean enforcedSignedCommits) {
        this.enforcedSignedCommits = enforcedSignedCommits;
        return this;
    }

    public BitbucketProjectBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketProject build() {
        return new BitbucketProject(type, links, uuid, key, owner, name, description, isPrivate, createdOn, updatedOn, hasPubliclyVisibleRepos, enforcedSignedCommits, additionalProperties);
    }
}
