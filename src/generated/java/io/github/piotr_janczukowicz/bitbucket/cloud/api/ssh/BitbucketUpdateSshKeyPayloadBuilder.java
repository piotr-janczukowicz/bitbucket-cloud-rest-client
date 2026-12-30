package io.github.piotr_janczukowicz.bitbucket.cloud.api.ssh;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketUpdateSshKeyPayloadBuilder {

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

    private BitbucketUpdateSshKeyPayloadBuilder() {}

    public static BitbucketUpdateSshKeyPayloadBuilder builder() {
        return new BitbucketUpdateSshKeyPayloadBuilder();
    }

    public static BitbucketUpdateSshKeyPayloadBuilder builder(final BitbucketUpdateSshKeyPayload from) {
        return new BitbucketUpdateSshKeyPayloadBuilder()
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

    public BitbucketUpdateSshKeyPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketUpdateSshKeyPayloadBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketUpdateSshKeyPayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public BitbucketUpdateSshKeyPayloadBuilder comment(final String comment) {
        this.comment = comment;
        return this;
    }

    public BitbucketUpdateSshKeyPayloadBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public BitbucketUpdateSshKeyPayloadBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketUpdateSshKeyPayloadBuilder lastUsed(final Instant lastUsed) {
        this.lastUsed = lastUsed;
        return this;
    }

    public BitbucketUpdateSshKeyPayloadBuilder links(final BitbucketSshAccountKeyLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketUpdateSshKeyPayloadBuilder owner(final BitbucketAccount owner) {
        this.owner = owner;
        return this;
    }

    public BitbucketUpdateSshKeyPayloadBuilder expiresOn(final OptionalNull<Instant> expiresOn) {
        this.expiresOn = expiresOn;
        return this;
    }

    public BitbucketUpdateSshKeyPayloadBuilder fingerprint(final String fingerprint) {
        this.fingerprint = fingerprint;
        return this;
    }

    public BitbucketUpdateSshKeyPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketUpdateSshKeyPayload build() {
        return new BitbucketUpdateSshKeyPayload(type, uuid, key, comment, label, createdOn, lastUsed, links, owner, expiresOn, fingerprint, additionalProperties);
    }
}
