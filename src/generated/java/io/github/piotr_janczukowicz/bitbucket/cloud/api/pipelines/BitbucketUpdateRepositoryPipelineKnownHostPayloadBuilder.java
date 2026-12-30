package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketUpdateRepositoryPipelineKnownHostPayloadBuilder {

    private String type;
    private String uuid;
    private String hostname;
    private BitbucketPipelineSshPublicKey publicKey;
    private Map<String, Object> additionalProperties;

    private BitbucketUpdateRepositoryPipelineKnownHostPayloadBuilder() {}

    public static BitbucketUpdateRepositoryPipelineKnownHostPayloadBuilder builder() {
        return new BitbucketUpdateRepositoryPipelineKnownHostPayloadBuilder();
    }

    public static BitbucketUpdateRepositoryPipelineKnownHostPayloadBuilder builder(final BitbucketUpdateRepositoryPipelineKnownHostPayload from) {
        return new BitbucketUpdateRepositoryPipelineKnownHostPayloadBuilder()
                .type(from.type())
                .uuid(from.uuid())
                .hostname(from.hostname())
                .publicKey(from.publicKey())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketUpdateRepositoryPipelineKnownHostPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketUpdateRepositoryPipelineKnownHostPayloadBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketUpdateRepositoryPipelineKnownHostPayloadBuilder hostname(final String hostname) {
        this.hostname = hostname;
        return this;
    }

    public BitbucketUpdateRepositoryPipelineKnownHostPayloadBuilder publicKey(final BitbucketPipelineSshPublicKey publicKey) {
        this.publicKey = publicKey;
        return this;
    }

    public BitbucketUpdateRepositoryPipelineKnownHostPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketUpdateRepositoryPipelineKnownHostPayload build() {
        return new BitbucketUpdateRepositoryPipelineKnownHostPayload(type, uuid, hostname, publicKey, additionalProperties);
    }
}
