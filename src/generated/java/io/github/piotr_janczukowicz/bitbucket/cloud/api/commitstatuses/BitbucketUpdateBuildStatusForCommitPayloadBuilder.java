package io.github.piotr_janczukowicz.bitbucket.cloud.api.commitstatuses;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommitStatusLinks;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommitStatusState;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketUpdateBuildStatusForCommitPayloadBuilder {

    private String type;
    private BitbucketCommitStatusLinks links;
    private String key;
    private String refname;
    private String url;
    private BitbucketCommitStatusState state;
    private String name;
    private String description;
    private Instant createdOn;
    private Instant updatedOn;
    private Map<String, Object> additionalProperties;

    private BitbucketUpdateBuildStatusForCommitPayloadBuilder() {}

    public static BitbucketUpdateBuildStatusForCommitPayloadBuilder builder() {
        return new BitbucketUpdateBuildStatusForCommitPayloadBuilder();
    }

    public static BitbucketUpdateBuildStatusForCommitPayloadBuilder builder(final BitbucketUpdateBuildStatusForCommitPayload from) {
        return new BitbucketUpdateBuildStatusForCommitPayloadBuilder()
                .type(from.type())
                .links(from.links())
                .key(from.key())
                .refname(from.refname())
                .url(from.url())
                .state(from.state())
                .name(from.name())
                .description(from.description())
                .createdOn(from.createdOn())
                .updatedOn(from.updatedOn())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketUpdateBuildStatusForCommitPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketUpdateBuildStatusForCommitPayloadBuilder links(final BitbucketCommitStatusLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketUpdateBuildStatusForCommitPayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public BitbucketUpdateBuildStatusForCommitPayloadBuilder refname(final String refname) {
        this.refname = refname;
        return this;
    }

    public BitbucketUpdateBuildStatusForCommitPayloadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public BitbucketUpdateBuildStatusForCommitPayloadBuilder state(final BitbucketCommitStatusState state) {
        this.state = state;
        return this;
    }

    public BitbucketUpdateBuildStatusForCommitPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketUpdateBuildStatusForCommitPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public BitbucketUpdateBuildStatusForCommitPayloadBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketUpdateBuildStatusForCommitPayloadBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketUpdateBuildStatusForCommitPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketUpdateBuildStatusForCommitPayload build() {
        return new BitbucketUpdateBuildStatusForCommitPayload(type, links, key, refname, url, state, name, description, createdOn, updatedOn, additionalProperties);
    }
}
