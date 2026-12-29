package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPipelineSshPublicKeyBuilder {

    private String type;
    private String keyType;
    private String key;
    private String md5Fingerprint;
    private String sha256Fingerprint;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineSshPublicKeyBuilder() {}

    public static BitbucketPipelineSshPublicKeyBuilder builder() {
        return new BitbucketPipelineSshPublicKeyBuilder();
    }

    public static BitbucketPipelineSshPublicKeyBuilder builder(final BitbucketPipelineSshPublicKey from) {
        return new BitbucketPipelineSshPublicKeyBuilder()
                .type(from.type())
                .keyType(from.keyType())
                .key(from.key())
                .md5Fingerprint(from.md5Fingerprint())
                .sha256Fingerprint(from.sha256Fingerprint())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineSshPublicKeyBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineSshPublicKeyBuilder keyType(final String keyType) {
        this.keyType = keyType;
        return this;
    }

    public BitbucketPipelineSshPublicKeyBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public BitbucketPipelineSshPublicKeyBuilder md5Fingerprint(final String md5Fingerprint) {
        this.md5Fingerprint = md5Fingerprint;
        return this;
    }

    public BitbucketPipelineSshPublicKeyBuilder sha256Fingerprint(final String sha256Fingerprint) {
        this.sha256Fingerprint = sha256Fingerprint;
        return this;
    }

    public BitbucketPipelineSshPublicKeyBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineSshPublicKey build() {
        return new BitbucketPipelineSshPublicKey(type, keyType, key, md5Fingerprint, sha256Fingerprint, additionalProperties);
    }
}
