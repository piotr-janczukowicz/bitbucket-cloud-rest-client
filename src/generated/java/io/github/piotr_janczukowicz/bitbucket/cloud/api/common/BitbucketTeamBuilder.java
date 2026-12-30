package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketTeamBuilder {

    private String type;
    private BitbucketTeamLinks links;
    private Instant createdOn;
    private String displayName;
    private String uuid;
    private Map<String, Object> additionalProperties;

    private BitbucketTeamBuilder() {}

    public static BitbucketTeamBuilder builder() {
        return new BitbucketTeamBuilder();
    }

    public static BitbucketTeamBuilder builder(final BitbucketTeam from) {
        return new BitbucketTeamBuilder()
                .type(from.type())
                .links(from.links())
                .createdOn(from.createdOn())
                .displayName(from.displayName())
                .uuid(from.uuid())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketTeamBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketTeamBuilder links(final BitbucketTeamLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketTeamBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketTeamBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public BitbucketTeamBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketTeamBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketTeam build() {
        return new BitbucketTeam(type, links, createdOn, displayName, uuid, additionalProperties);
    }
}
