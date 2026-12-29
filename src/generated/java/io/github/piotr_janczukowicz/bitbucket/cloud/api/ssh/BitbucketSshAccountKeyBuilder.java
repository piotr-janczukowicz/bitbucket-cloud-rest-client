package io.github.piotr_janczukowicz.bitbucket.cloud.api.ssh;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketSshAccountKeyBuilder {

    private String type;
    private String uuid;
    private String key;
    private String comment;
    private String label;
    private Instant createdOn;
    private Instant lastUsed;
    private BitbucketSshAccountKeyLinks links;
    private BitbucketAccount owner;
    private Instant expiresOn;
    private String fingerprint;
    private Map<String, Object> additionalProperties;

    private BitbucketSshAccountKeyBuilder() {}

    public static BitbucketSshAccountKeyBuilder builder() {
        return new BitbucketSshAccountKeyBuilder();
    }

    public static BitbucketSshAccountKeyBuilder builder(final BitbucketSshAccountKey from) {
        return new BitbucketSshAccountKeyBuilder()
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

    public BitbucketSshAccountKeyBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketSshAccountKeyBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketSshAccountKeyBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public BitbucketSshAccountKeyBuilder comment(final String comment) {
        this.comment = comment;
        return this;
    }

    public BitbucketSshAccountKeyBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public BitbucketSshAccountKeyBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketSshAccountKeyBuilder lastUsed(final Instant lastUsed) {
        this.lastUsed = lastUsed;
        return this;
    }

    public BitbucketSshAccountKeyBuilder links(final BitbucketSshAccountKeyLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketSshAccountKeyBuilder owner(final BitbucketAccount owner) {
        this.owner = owner;
        return this;
    }

    public BitbucketSshAccountKeyBuilder expiresOn(final Instant expiresOn) {
        this.expiresOn = expiresOn;
        return this;
    }

    public BitbucketSshAccountKeyBuilder fingerprint(final String fingerprint) {
        this.fingerprint = fingerprint;
        return this;
    }

    public BitbucketSshAccountKeyBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketSshAccountKey build() {
        return new BitbucketSshAccountKey(type, uuid, key, comment, label, createdOn, lastUsed, links, owner, expiresOn, fingerprint, additionalProperties);
    }
}
