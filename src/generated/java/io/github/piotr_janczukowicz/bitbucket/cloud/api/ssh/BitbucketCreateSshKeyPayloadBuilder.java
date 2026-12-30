package io.github.piotr_janczukowicz.bitbucket.cloud.api.ssh;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketCreateSshKeyPayloadBuilder {

    private String type;
    private String uuid;
    private String key;
    private String comment;
    private String label;
    private Instant createdOn;
    private Instant lastUsed;
    private BitbucketSshAccountKeyLinks links;
    private BitbucketAccount owner;
    private OptionalNull<Instant> expiresOn;
    private String fingerprint;
    private Map<String, Object> additionalProperties;

    private BitbucketCreateSshKeyPayloadBuilder() {}

    public static BitbucketCreateSshKeyPayloadBuilder builder() {
        return new BitbucketCreateSshKeyPayloadBuilder();
    }

    public static BitbucketCreateSshKeyPayloadBuilder builder(final BitbucketCreateSshKeyPayload from) {
        return new BitbucketCreateSshKeyPayloadBuilder()
                .type(from.type())
                .uuid(from.uuid())
                .key(from.key())
                .comment(from.comment())
                .label(from.label())
                .createdOn(from.createdOn())
                .lastUsed(from.lastUsed())
                .links(from.links())
                .owner(from.owner())
                .expiresOn(from.expiresOn())
                .fingerprint(from.fingerprint())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCreateSshKeyPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCreateSshKeyPayloadBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketCreateSshKeyPayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public BitbucketCreateSshKeyPayloadBuilder comment(final String comment) {
        this.comment = comment;
        return this;
    }

    public BitbucketCreateSshKeyPayloadBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public BitbucketCreateSshKeyPayloadBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketCreateSshKeyPayloadBuilder lastUsed(final Instant lastUsed) {
        this.lastUsed = lastUsed;
        return this;
    }

    public BitbucketCreateSshKeyPayloadBuilder links(final BitbucketSshAccountKeyLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCreateSshKeyPayloadBuilder owner(final BitbucketAccount owner) {
        this.owner = owner;
        return this;
    }

    public BitbucketCreateSshKeyPayloadBuilder expiresOn(final OptionalNull<Instant> expiresOn) {
        this.expiresOn = expiresOn;
        return this;
    }

    public BitbucketCreateSshKeyPayloadBuilder fingerprint(final String fingerprint) {
        this.fingerprint = fingerprint;
        return this;
    }

    public BitbucketCreateSshKeyPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCreateSshKeyPayload build() {
        return new BitbucketCreateSshKeyPayload(type, uuid, key, comment, label, createdOn, lastUsed, links, owner, expiresOn, fingerprint, additionalProperties);
    }
}
