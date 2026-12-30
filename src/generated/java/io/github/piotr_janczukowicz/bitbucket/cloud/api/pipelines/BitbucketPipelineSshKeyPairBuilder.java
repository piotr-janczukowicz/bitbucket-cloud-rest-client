package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPipelineSshKeyPairBuilder {

    private String type;
    private String privateKey;
    private String publicKey;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineSshKeyPairBuilder() {}

    public static BitbucketPipelineSshKeyPairBuilder builder() {
        return new BitbucketPipelineSshKeyPairBuilder();
    }

    public static BitbucketPipelineSshKeyPairBuilder builder(final BitbucketPipelineSshKeyPair from) {
        return new BitbucketPipelineSshKeyPairBuilder()
                .type(from.type())
                .privateKey(from.privateKey())
                .publicKey(from.publicKey())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineSshKeyPairBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineSshKeyPairBuilder privateKey(final String privateKey) {
        this.privateKey = privateKey;
        return this;
    }

    public BitbucketPipelineSshKeyPairBuilder publicKey(final String publicKey) {
        this.publicKey = publicKey;
        return this;
    }

    public BitbucketPipelineSshKeyPairBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineSshKeyPair build() {
        return new BitbucketPipelineSshKeyPair(type, privateKey, publicKey, additionalProperties);
    }
}
