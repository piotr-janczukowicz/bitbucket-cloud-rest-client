package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPipelineRunnerOauthClientBuilder {

    private String type;
    private String id;
    private String secret;
    private String tokenEndpoint;
    private String audience;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineRunnerOauthClientBuilder() {}

    public static BitbucketPipelineRunnerOauthClientBuilder builder() {
        return new BitbucketPipelineRunnerOauthClientBuilder();
    }

    public static BitbucketPipelineRunnerOauthClientBuilder builder(final BitbucketPipelineRunnerOauthClient from) {
        return new BitbucketPipelineRunnerOauthClientBuilder()
                .type(from.type())
                .id(from.id())
                .secret(from.secret())
                .tokenEndpoint(from.tokenEndpoint())
                .audience(from.audience())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineRunnerOauthClientBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineRunnerOauthClientBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public BitbucketPipelineRunnerOauthClientBuilder secret(final String secret) {
        this.secret = secret;
        return this;
    }

    public BitbucketPipelineRunnerOauthClientBuilder tokenEndpoint(final String tokenEndpoint) {
        this.tokenEndpoint = tokenEndpoint;
        return this;
    }

    public BitbucketPipelineRunnerOauthClientBuilder audience(final String audience) {
        this.audience = audience;
        return this;
    }

    public BitbucketPipelineRunnerOauthClientBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineRunnerOauthClient build() {
        return new BitbucketPipelineRunnerOauthClient(type, id, secret, tokenEndpoint, audience, additionalProperties);
    }
}
