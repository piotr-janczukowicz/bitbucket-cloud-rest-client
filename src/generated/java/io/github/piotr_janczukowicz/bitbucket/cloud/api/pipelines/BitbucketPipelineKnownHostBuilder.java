package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPipelineKnownHostBuilder {

    private String type;
    private String uuid;
    private String hostname;
    private BitbucketPipelineSshPublicKey publicKey;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineKnownHostBuilder() {}

    public static BitbucketPipelineKnownHostBuilder builder() {
        return new BitbucketPipelineKnownHostBuilder();
    }

    public static BitbucketPipelineKnownHostBuilder builder(final BitbucketPipelineKnownHost from) {
        return new BitbucketPipelineKnownHostBuilder()
                .type(from.type())
                .uuid(from.uuid())
                .hostname(from.hostname())
                .publicKey(from.publicKey())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineKnownHostBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineKnownHostBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketPipelineKnownHostBuilder hostname(final String hostname) {
        this.hostname = hostname;
        return this;
    }

    public BitbucketPipelineKnownHostBuilder publicKey(final BitbucketPipelineSshPublicKey publicKey) {
        this.publicKey = publicKey;
        return this;
    }

    public BitbucketPipelineKnownHostBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineKnownHost build() {
        return new BitbucketPipelineKnownHost(type, uuid, hostname, publicKey, additionalProperties);
    }
}
