package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketUpdateRepositoryPipelineKeyPairPayloadBuilder {

    private String type;
    private String privateKey;
    private String publicKey;
    private Map<String, Object> additionalProperties;

    private BitbucketUpdateRepositoryPipelineKeyPairPayloadBuilder() {}

    public static BitbucketUpdateRepositoryPipelineKeyPairPayloadBuilder builder() {
        return new BitbucketUpdateRepositoryPipelineKeyPairPayloadBuilder();
    }

    public static BitbucketUpdateRepositoryPipelineKeyPairPayloadBuilder builder(final BitbucketUpdateRepositoryPipelineKeyPairPayload from) {
        return new BitbucketUpdateRepositoryPipelineKeyPairPayloadBuilder()
                .type(from.type())
                .privateKey(from.privateKey())
                .publicKey(from.publicKey())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketUpdateRepositoryPipelineKeyPairPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketUpdateRepositoryPipelineKeyPairPayloadBuilder privateKey(final String privateKey) {
        this.privateKey = privateKey;
        return this;
    }

    public BitbucketUpdateRepositoryPipelineKeyPairPayloadBuilder publicKey(final String publicKey) {
        this.publicKey = publicKey;
        return this;
    }

    public BitbucketUpdateRepositoryPipelineKeyPairPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketUpdateRepositoryPipelineKeyPairPayload build() {
        return new BitbucketUpdateRepositoryPipelineKeyPairPayload(type, privateKey, publicKey, additionalProperties);
    }
}
