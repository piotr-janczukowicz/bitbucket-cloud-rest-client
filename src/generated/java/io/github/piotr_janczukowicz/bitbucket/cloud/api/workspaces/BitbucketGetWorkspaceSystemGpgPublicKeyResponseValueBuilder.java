package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class BitbucketGetWorkspaceSystemGpgPublicKeyResponseValueBuilder {

    private String type;
    private String key;
    private String fingerprint;
    private Instant createdOn;
    private Instant expiresOn;

    private BitbucketGetWorkspaceSystemGpgPublicKeyResponseValueBuilder() {}

    public static BitbucketGetWorkspaceSystemGpgPublicKeyResponseValueBuilder builder() {
        return new BitbucketGetWorkspaceSystemGpgPublicKeyResponseValueBuilder();
    }

    public static BitbucketGetWorkspaceSystemGpgPublicKeyResponseValueBuilder builder(final BitbucketGetWorkspaceSystemGpgPublicKeyResponseValue from) {
        return new BitbucketGetWorkspaceSystemGpgPublicKeyResponseValueBuilder()
                .type(from.type())
                .key(from.key())
                .fingerprint(from.fingerprint())
                .createdOn(from.createdOn())
                .expiresOn(from.expiresOn());
    }

    public BitbucketGetWorkspaceSystemGpgPublicKeyResponseValueBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketGetWorkspaceSystemGpgPublicKeyResponseValueBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public BitbucketGetWorkspaceSystemGpgPublicKeyResponseValueBuilder fingerprint(final String fingerprint) {
        this.fingerprint = fingerprint;
        return this;
    }

    public BitbucketGetWorkspaceSystemGpgPublicKeyResponseValueBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketGetWorkspaceSystemGpgPublicKeyResponseValueBuilder expiresOn(final Instant expiresOn) {
        this.expiresOn = expiresOn;
        return this;
    }

    public BitbucketGetWorkspaceSystemGpgPublicKeyResponseValue build() {
        return new BitbucketGetWorkspaceSystemGpgPublicKeyResponseValue(type, key, fingerprint, createdOn, expiresOn);
    }
}
