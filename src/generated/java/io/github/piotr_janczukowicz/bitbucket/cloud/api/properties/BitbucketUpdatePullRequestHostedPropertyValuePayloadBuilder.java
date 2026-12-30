package io.github.piotr_janczukowicz.bitbucket.cloud.api.properties;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketUpdatePullRequestHostedPropertyValuePayloadBuilder {

    private List<BitbucketApplicationPropertyAttribute> attributes;
    private Map<String, Object> additionalProperties;

    private BitbucketUpdatePullRequestHostedPropertyValuePayloadBuilder() {}

    public static BitbucketUpdatePullRequestHostedPropertyValuePayloadBuilder builder() {
        return new BitbucketUpdatePullRequestHostedPropertyValuePayloadBuilder();
    }

    public static BitbucketUpdatePullRequestHostedPropertyValuePayloadBuilder builder(final BitbucketUpdatePullRequestHostedPropertyValuePayload from) {
        return new BitbucketUpdatePullRequestHostedPropertyValuePayloadBuilder()
                .attributes(from.attributes())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketUpdatePullRequestHostedPropertyValuePayloadBuilder attributes(final List<BitbucketApplicationPropertyAttribute> attributes) {
        this.attributes = attributes;
        return this;
    }

    public BitbucketUpdatePullRequestHostedPropertyValuePayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketUpdatePullRequestHostedPropertyValuePayload build() {
        return new BitbucketUpdatePullRequestHostedPropertyValuePayload(attributes, additionalProperties);
    }
}
