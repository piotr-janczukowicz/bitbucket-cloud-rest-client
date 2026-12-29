package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketMergePullRequestPayloadBuilder {

    private String type;
    private String message;
    private Boolean closeSourceBranch;
    private BitbucketMergePullRequestMergeStrategy mergeStrategy;
    private Map<String, Object> additionalProperties;

    private BitbucketMergePullRequestPayloadBuilder() {}

    public static BitbucketMergePullRequestPayloadBuilder builder() {
        return new BitbucketMergePullRequestPayloadBuilder();
    }

    public static BitbucketMergePullRequestPayloadBuilder builder(final BitbucketMergePullRequestPayload from) {
        return new BitbucketMergePullRequestPayloadBuilder()
                .type(from.type())
                .message(from.message())
                .closeSourceBranch(from.closeSourceBranch())
                .mergeStrategy(from.mergeStrategy())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketMergePullRequestPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketMergePullRequestPayloadBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public BitbucketMergePullRequestPayloadBuilder closeSourceBranch(final Boolean closeSourceBranch) {
        this.closeSourceBranch = closeSourceBranch;
        return this;
    }

    public BitbucketMergePullRequestPayloadBuilder mergeStrategy(final BitbucketMergePullRequestMergeStrategy mergeStrategy) {
        this.mergeStrategy = mergeStrategy;
        return this;
    }

    public BitbucketMergePullRequestPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketMergePullRequestPayload build() {
        return new BitbucketMergePullRequestPayload(type, message, closeSourceBranch, mergeStrategy, additionalProperties);
    }
}
