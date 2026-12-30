package io.github.piotr_janczukowicz.bitbucket.cloud.api.commitstatuses;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommitStatusLinks;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommitStatusState;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketCreateBuildStatusForCommitPayloadBuilder {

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

    private BitbucketCreateBuildStatusForCommitPayloadBuilder() {}

    public static BitbucketCreateBuildStatusForCommitPayloadBuilder builder() {
        return new BitbucketCreateBuildStatusForCommitPayloadBuilder();
    }

    public static BitbucketCreateBuildStatusForCommitPayloadBuilder builder(final BitbucketCreateBuildStatusForCommitPayload from) {
        return new BitbucketCreateBuildStatusForCommitPayloadBuilder()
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

    public BitbucketCreateBuildStatusForCommitPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCreateBuildStatusForCommitPayloadBuilder links(final BitbucketCommitStatusLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCreateBuildStatusForCommitPayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public BitbucketCreateBuildStatusForCommitPayloadBuilder refname(final String refname) {
        this.refname = refname;
        return this;
    }

    public BitbucketCreateBuildStatusForCommitPayloadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public BitbucketCreateBuildStatusForCommitPayloadBuilder state(final BitbucketCommitStatusState state) {
        this.state = state;
        return this;
    }

    public BitbucketCreateBuildStatusForCommitPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCreateBuildStatusForCommitPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public BitbucketCreateBuildStatusForCommitPayloadBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketCreateBuildStatusForCommitPayloadBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketCreateBuildStatusForCommitPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCreateBuildStatusForCommitPayload build() {
        return new BitbucketCreateBuildStatusForCommitPayload(type, links, key, refname, url, state, name, description, createdOn, updatedOn, additionalProperties);
    }
}
