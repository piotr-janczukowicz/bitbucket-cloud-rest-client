package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRepository;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketDeployKeyBuilder {

    private String type;
    private String key;
    private BitbucketRepository repository;
    private String comment;
    private String label;
    private Instant addedOn;
    private Instant lastUsed;
    private BitbucketDeployKeyLinks links;
    private BitbucketAccount owner;
    private Long id;
    private Map<String, Object> additionalProperties;

    private BitbucketDeployKeyBuilder() {}

    public static BitbucketDeployKeyBuilder builder() {
        return new BitbucketDeployKeyBuilder();
    }

    public static BitbucketDeployKeyBuilder builder(final BitbucketDeployKey from) {
        return new BitbucketDeployKeyBuilder()
                .type(from.type())
                .key(from.key())
                .repository(from.repository())
                .comment(from.comment())
                .label(from.label())
                .addedOn(from.addedOn())
                .lastUsed(from.lastUsed())
                .links(from.links())
                .owner(from.owner())
                .id(from.id())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketDeployKeyBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketDeployKeyBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public BitbucketDeployKeyBuilder repository(final BitbucketRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketDeployKeyBuilder comment(final String comment) {
        this.comment = comment;
        return this;
    }

    public BitbucketDeployKeyBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public BitbucketDeployKeyBuilder addedOn(final Instant addedOn) {
        this.addedOn = addedOn;
        return this;
    }

    public BitbucketDeployKeyBuilder lastUsed(final Instant lastUsed) {
        this.lastUsed = lastUsed;
        return this;
    }

    public BitbucketDeployKeyBuilder links(final BitbucketDeployKeyLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketDeployKeyBuilder owner(final BitbucketAccount owner) {
        this.owner = owner;
        return this;
    }

    public BitbucketDeployKeyBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public BitbucketDeployKeyBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketDeployKey build() {
        return new BitbucketDeployKey(type, key, repository, comment, label, addedOn, lastUsed, links, owner, id, additionalProperties);
    }
}
