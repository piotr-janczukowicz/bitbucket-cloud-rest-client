package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketCreateRepositoryPipelineKnownHostPayloadBuilder {

    private String type;
    private String uuid;
    private String hostname;
    private BitbucketPipelineSshPublicKey publicKey;
    private Map<String, Object> additionalProperties;

    private BitbucketCreateRepositoryPipelineKnownHostPayloadBuilder() {}

    public static BitbucketCreateRepositoryPipelineKnownHostPayloadBuilder builder() {
        return new BitbucketCreateRepositoryPipelineKnownHostPayloadBuilder();
    }

    public static BitbucketCreateRepositoryPipelineKnownHostPayloadBuilder builder(final BitbucketCreateRepositoryPipelineKnownHostPayload from) {
        return new BitbucketCreateRepositoryPipelineKnownHostPayloadBuilder()
                .type(from.type())
                .uuid(from.uuid())
                .hostname(from.hostname())
                .publicKey(from.publicKey())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCreateRepositoryPipelineKnownHostPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCreateRepositoryPipelineKnownHostPayloadBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketCreateRepositoryPipelineKnownHostPayloadBuilder hostname(final String hostname) {
        this.hostname = hostname;
        return this;
    }

    public BitbucketCreateRepositoryPipelineKnownHostPayloadBuilder publicKey(final BitbucketPipelineSshPublicKey publicKey) {
        this.publicKey = publicKey;
        return this;
    }

    public BitbucketCreateRepositoryPipelineKnownHostPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCreateRepositoryPipelineKnownHostPayload build() {
        return new BitbucketCreateRepositoryPipelineKnownHostPayload(type, uuid, hostname, publicKey, additionalProperties);
    }
}
