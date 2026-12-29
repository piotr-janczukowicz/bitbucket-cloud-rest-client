package io.github.piotr_janczukowicz.bitbucket.cloud.api.gpg;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketCreateGpgKeyPayloadBuilder {

    private String type;
    private BitbucketAccount owner;
    private String key;
    private String keyId;
    private String fingerprint;
    private String parentFingerprint;
    private String name;
    private OptionalNull<Instant> expiresOn;
    private Instant createdOn;
    private Instant addedOn;
    private Instant lastUsed;
    private List<BitbucketGpgAccountKey> subkeys;
    private BitbucketGpgAccountKeyLinks links;
    private Map<String, Object> additionalProperties;

    private BitbucketCreateGpgKeyPayloadBuilder() {}

    public static BitbucketCreateGpgKeyPayloadBuilder builder() {
        return new BitbucketCreateGpgKeyPayloadBuilder();
    }

    public static BitbucketCreateGpgKeyPayloadBuilder builder(final BitbucketCreateGpgKeyPayload from) {
        return new BitbucketCreateGpgKeyPayloadBuilder()
                .type(from.type())
                .owner(from.owner())
                .key(from.key())
                .keyId(from.keyId())
                .fingerprint(from.fingerprint())
                .parentFingerprint(from.parentFingerprint())
                .name(from.name())
                .expiresOn(from.expiresOn())
                .createdOn(from.createdOn())
                .addedOn(from.addedOn())
                .lastUsed(from.lastUsed())
                .subkeys(from.subkeys())
                .links(from.links())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCreateGpgKeyPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCreateGpgKeyPayloadBuilder owner(final BitbucketAccount owner) {
        this.owner = owner;
        return this;
    }

    public BitbucketCreateGpgKeyPayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public BitbucketCreateGpgKeyPayloadBuilder keyId(final String keyId) {
        this.keyId = keyId;
        return this;
    }

    public BitbucketCreateGpgKeyPayloadBuilder fingerprint(final String fingerprint) {
        this.fingerprint = fingerprint;
        return this;
    }

    public BitbucketCreateGpgKeyPayloadBuilder parentFingerprint(final String parentFingerprint) {
        this.parentFingerprint = parentFingerprint;
        return this;
    }

    public BitbucketCreateGpgKeyPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCreateGpgKeyPayloadBuilder expiresOn(final OptionalNull<Instant> expiresOn) {
        this.expiresOn = expiresOn;
        return this;
    }

    public BitbucketCreateGpgKeyPayloadBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketCreateGpgKeyPayloadBuilder addedOn(final Instant addedOn) {
        this.addedOn = addedOn;
        return this;
    }

    public BitbucketCreateGpgKeyPayloadBuilder lastUsed(final Instant lastUsed) {
        this.lastUsed = lastUsed;
        return this;
    }

    public BitbucketCreateGpgKeyPayloadBuilder subkeys(final List<BitbucketGpgAccountKey> subkeys) {
        this.subkeys = subkeys;
        return this;
    }

    public BitbucketCreateGpgKeyPayloadBuilder links(final BitbucketGpgAccountKeyLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCreateGpgKeyPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCreateGpgKeyPayload build() {
        return new BitbucketCreateGpgKeyPayload(type, owner, key, keyId, fingerprint, parentFingerprint, name, expiresOn, createdOn, addedOn, lastUsed, subkeys, links, additionalProperties);
    }
}
