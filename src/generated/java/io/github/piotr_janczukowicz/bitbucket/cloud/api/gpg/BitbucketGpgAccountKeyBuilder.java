package io.github.piotr_janczukowicz.bitbucket.cloud.api.gpg;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketGpgAccountKeyBuilder {

    private String type;
    private BitbucketAccount owner;
    private String key;
    private String keyId;
    private String fingerprint;
    private String parentFingerprint;
    private String name;
    private Instant expiresOn;
    private Instant createdOn;
    private Instant addedOn;
    private Instant lastUsed;
    private List<BitbucketGpgAccountKey> subkeys;
    private BitbucketGpgAccountKeyLinks links;
    private Map<String, Object> additionalProperties;

    private BitbucketGpgAccountKeyBuilder() {}

    public static BitbucketGpgAccountKeyBuilder builder() {
        return new BitbucketGpgAccountKeyBuilder();
    }

    public static BitbucketGpgAccountKeyBuilder builder(final BitbucketGpgAccountKey from) {
        return new BitbucketGpgAccountKeyBuilder()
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

    public BitbucketGpgAccountKeyBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketGpgAccountKeyBuilder owner(final BitbucketAccount owner) {
        this.owner = owner;
        return this;
    }

    public BitbucketGpgAccountKeyBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public BitbucketGpgAccountKeyBuilder keyId(final String keyId) {
        this.keyId = keyId;
        return this;
    }

    public BitbucketGpgAccountKeyBuilder fingerprint(final String fingerprint) {
        this.fingerprint = fingerprint;
        return this;
    }

    public BitbucketGpgAccountKeyBuilder parentFingerprint(final String parentFingerprint) {
        this.parentFingerprint = parentFingerprint;
        return this;
    }

    public BitbucketGpgAccountKeyBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketGpgAccountKeyBuilder expiresOn(final Instant expiresOn) {
        this.expiresOn = expiresOn;
        return this;
    }

    public BitbucketGpgAccountKeyBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketGpgAccountKeyBuilder addedOn(final Instant addedOn) {
        this.addedOn = addedOn;
        return this;
    }

    public BitbucketGpgAccountKeyBuilder lastUsed(final Instant lastUsed) {
        this.lastUsed = lastUsed;
        return this;
    }

    public BitbucketGpgAccountKeyBuilder subkeys(final List<BitbucketGpgAccountKey> subkeys) {
        this.subkeys = subkeys;
        return this;
    }

    public BitbucketGpgAccountKeyBuilder links(final BitbucketGpgAccountKeyLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketGpgAccountKeyBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketGpgAccountKey build() {
        return new BitbucketGpgAccountKey(type, owner, key, keyId, fingerprint, parentFingerprint, name, expiresOn, createdOn, addedOn, lastUsed, subkeys, links, additionalProperties);
    }
}
