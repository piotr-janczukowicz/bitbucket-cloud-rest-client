package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRepository;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketCreateRepositoryDeployKeyPayloadBuilder {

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

    private BitbucketCreateRepositoryDeployKeyPayloadBuilder() {}

    public static BitbucketCreateRepositoryDeployKeyPayloadBuilder builder() {
        return new BitbucketCreateRepositoryDeployKeyPayloadBuilder();
    }

    public static BitbucketCreateRepositoryDeployKeyPayloadBuilder builder(final BitbucketCreateRepositoryDeployKeyPayload from) {
        return new BitbucketCreateRepositoryDeployKeyPayloadBuilder()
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

    public BitbucketCreateRepositoryDeployKeyPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCreateRepositoryDeployKeyPayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public BitbucketCreateRepositoryDeployKeyPayloadBuilder repository(final BitbucketRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketCreateRepositoryDeployKeyPayloadBuilder comment(final String comment) {
        this.comment = comment;
        return this;
    }

    public BitbucketCreateRepositoryDeployKeyPayloadBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public BitbucketCreateRepositoryDeployKeyPayloadBuilder addedOn(final Instant addedOn) {
        this.addedOn = addedOn;
        return this;
    }

    public BitbucketCreateRepositoryDeployKeyPayloadBuilder lastUsed(final OptionalNull<Instant> lastUsed) {
        this.lastUsed = lastUsed;
        return this;
    }

    public BitbucketCreateRepositoryDeployKeyPayloadBuilder links(final BitbucketDeployKeyLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCreateRepositoryDeployKeyPayloadBuilder owner(final BitbucketAccount owner) {
        this.owner = owner;
        return this;
    }

    public BitbucketCreateRepositoryDeployKeyPayloadBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public BitbucketCreateRepositoryDeployKeyPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCreateRepositoryDeployKeyPayload build() {
        return new BitbucketCreateRepositoryDeployKeyPayload(type, key, repository, comment, label, addedOn, lastUsed, links, owner, id, additionalProperties);
    }
}
