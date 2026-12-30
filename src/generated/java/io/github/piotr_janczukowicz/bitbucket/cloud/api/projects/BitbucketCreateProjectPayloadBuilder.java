package io.github.piotr_janczukowicz.bitbucket.cloud.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketProjectLinks;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketTeam;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketCreateProjectPayloadBuilder {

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

    private BitbucketCreateProjectPayloadBuilder() {}

    public static BitbucketCreateProjectPayloadBuilder builder() {
        return new BitbucketCreateProjectPayloadBuilder();
    }

    public static BitbucketCreateProjectPayloadBuilder builder(final BitbucketCreateProjectPayload from) {
        return new BitbucketCreateProjectPayloadBuilder()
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

    public BitbucketCreateProjectPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCreateProjectPayloadBuilder links(final BitbucketProjectLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCreateProjectPayloadBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketCreateProjectPayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public BitbucketCreateProjectPayloadBuilder owner(final BitbucketTeam owner) {
        this.owner = owner;
        return this;
    }

    public BitbucketCreateProjectPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCreateProjectPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public BitbucketCreateProjectPayloadBuilder isPrivate(final Boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public BitbucketCreateProjectPayloadBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketCreateProjectPayloadBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketCreateProjectPayloadBuilder hasPubliclyVisibleRepos(final Boolean hasPubliclyVisibleRepos) {
        this.hasPubliclyVisibleRepos = hasPubliclyVisibleRepos;
        return this;
    }

    public BitbucketCreateProjectPayloadBuilder enforcedSignedCommits(final Boolean enforcedSignedCommits) {
        this.enforcedSignedCommits = enforcedSignedCommits;
        return this;
    }

    public BitbucketCreateProjectPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCreateProjectPayload build() {
        return new BitbucketCreateProjectPayload(type, links, uuid, key, owner, name, description, isPrivate, createdOn, updatedOn, hasPubliclyVisibleRepos, enforcedSignedCommits, additionalProperties);
    }
}
