package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketCommitStatusBuilder {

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

    private BitbucketCommitStatusBuilder() {}

    public static BitbucketCommitStatusBuilder builder() {
        return new BitbucketCommitStatusBuilder();
    }

    public static BitbucketCommitStatusBuilder builder(final BitbucketCommitStatus from) {
        return new BitbucketCommitStatusBuilder()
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

    public BitbucketCommitStatusBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCommitStatusBuilder links(final BitbucketCommitStatusLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCommitStatusBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public BitbucketCommitStatusBuilder refname(final String refname) {
        this.refname = refname;
        return this;
    }

    public BitbucketCommitStatusBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public BitbucketCommitStatusBuilder state(final BitbucketCommitStatusState state) {
        this.state = state;
        return this;
    }

    public BitbucketCommitStatusBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCommitStatusBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public BitbucketCommitStatusBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketCommitStatusBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketCommitStatusBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCommitStatus build() {
        return new BitbucketCommitStatus(type, links, key, refname, url, state, name, description, createdOn, updatedOn, additionalProperties);
    }
}
