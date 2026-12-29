package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRepository;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketUpdateRepositoryDeployKeyPayloadBuilder {

    private String type;
    private String key;
    private BitbucketRepository repository;
    private String comment;
    private String label;
    private Instant addedOn;
    private OptionalNull<Instant> lastUsed;
    private BitbucketDeployKeyLinks links;
    private BitbucketAccount owner;
    private Long id;
    private Map<String, Object> additionalProperties;

    private BitbucketUpdateRepositoryDeployKeyPayloadBuilder() {}

    public static BitbucketUpdateRepositoryDeployKeyPayloadBuilder builder() {
        return new BitbucketUpdateRepositoryDeployKeyPayloadBuilder();
    }

    public static BitbucketUpdateRepositoryDeployKeyPayloadBuilder builder(final BitbucketUpdateRepositoryDeployKeyPayload from) {
        return new BitbucketUpdateRepositoryDeployKeyPayloadBuilder()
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

    public BitbucketUpdateRepositoryDeployKeyPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketUpdateRepositoryDeployKeyPayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public BitbucketUpdateRepositoryDeployKeyPayloadBuilder repository(final BitbucketRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketUpdateRepositoryDeployKeyPayloadBuilder comment(final String comment) {
        this.comment = comment;
        return this;
    }

    public BitbucketUpdateRepositoryDeployKeyPayloadBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public BitbucketUpdateRepositoryDeployKeyPayloadBuilder addedOn(final Instant addedOn) {
        this.addedOn = addedOn;
        return this;
    }

    public BitbucketUpdateRepositoryDeployKeyPayloadBuilder lastUsed(final OptionalNull<Instant> lastUsed) {
        this.lastUsed = lastUsed;
        return this;
    }

    public BitbucketUpdateRepositoryDeployKeyPayloadBuilder links(final BitbucketDeployKeyLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketUpdateRepositoryDeployKeyPayloadBuilder owner(final BitbucketAccount owner) {
        this.owner = owner;
        return this;
    }

    public BitbucketUpdateRepositoryDeployKeyPayloadBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public BitbucketUpdateRepositoryDeployKeyPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketUpdateRepositoryDeployKeyPayload build() {
        return new BitbucketUpdateRepositoryDeployKeyPayload(type, key, repository, comment, label, addedOn, lastUsed, links, owner, id, additionalProperties);
    }
}
