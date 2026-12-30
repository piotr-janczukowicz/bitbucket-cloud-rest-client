package io.github.piotr_janczukowicz.bitbucket.cloud.api.properties;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketUpdateCommitHostedPropertyValuePayloadBuilder {

    private List<BitbucketApplicationPropertyAttribute> attributes;
    private Map<String, Object> additionalProperties;

    private BitbucketUpdateCommitHostedPropertyValuePayloadBuilder() {}

    public static BitbucketUpdateCommitHostedPropertyValuePayloadBuilder builder() {
        return new BitbucketUpdateCommitHostedPropertyValuePayloadBuilder();
    }

    public static BitbucketUpdateCommitHostedPropertyValuePayloadBuilder builder(final BitbucketUpdateCommitHostedPropertyValuePayload from) {
        return new BitbucketUpdateCommitHostedPropertyValuePayloadBuilder()
                .attributes(from.attributes())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketUpdateCommitHostedPropertyValuePayloadBuilder attributes(final List<BitbucketApplicationPropertyAttribute> attributes) {
        this.attributes = attributes;
        return this;
    }

    public BitbucketUpdateCommitHostedPropertyValuePayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketUpdateCommitHostedPropertyValuePayload build() {
        return new BitbucketUpdateCommitHostedPropertyValuePayload(attributes, additionalProperties);
    }
}
