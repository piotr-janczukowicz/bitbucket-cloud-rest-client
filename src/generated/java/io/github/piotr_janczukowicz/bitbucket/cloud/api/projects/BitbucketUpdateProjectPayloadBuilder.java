package io.github.piotr_janczukowicz.bitbucket.cloud.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketProjectLinks;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketTeam;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketUpdateProjectPayloadBuilder {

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

    private BitbucketUpdateProjectPayloadBuilder() {}

    public static BitbucketUpdateProjectPayloadBuilder builder() {
        return new BitbucketUpdateProjectPayloadBuilder();
    }

    public static BitbucketUpdateProjectPayloadBuilder builder(final BitbucketUpdateProjectPayload from) {
        return new BitbucketUpdateProjectPayloadBuilder()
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

    public BitbucketUpdateProjectPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketUpdateProjectPayloadBuilder links(final BitbucketProjectLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketUpdateProjectPayloadBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketUpdateProjectPayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public BitbucketUpdateProjectPayloadBuilder owner(final BitbucketTeam owner) {
        this.owner = owner;
        return this;
    }

    public BitbucketUpdateProjectPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketUpdateProjectPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public BitbucketUpdateProjectPayloadBuilder isPrivate(final Boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public BitbucketUpdateProjectPayloadBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketUpdateProjectPayloadBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketUpdateProjectPayloadBuilder hasPubliclyVisibleRepos(final Boolean hasPubliclyVisibleRepos) {
        this.hasPubliclyVisibleRepos = hasPubliclyVisibleRepos;
        return this;
    }

    public BitbucketUpdateProjectPayloadBuilder enforcedSignedCommits(final Boolean enforcedSignedCommits) {
        this.enforcedSignedCommits = enforcedSignedCommits;
        return this;
    }

    public BitbucketUpdateProjectPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketUpdateProjectPayload build() {
        return new BitbucketUpdateProjectPayload(type, links, uuid, key, owner, name, description, isPrivate, createdOn, updatedOn, hasPubliclyVisibleRepos, enforcedSignedCommits, additionalProperties);
    }
}
