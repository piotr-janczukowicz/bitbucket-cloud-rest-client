package io.github.piotr_janczukowicz.bitbucket.cloud.api.properties;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketUpdateRepositoryHostedPropertyValuePayloadBuilder {

    private List<BitbucketApplicationPropertyAttribute> attributes;
    private Map<String, Object> additionalProperties;

    private BitbucketUpdateRepositoryHostedPropertyValuePayloadBuilder() {}

    public static BitbucketUpdateRepositoryHostedPropertyValuePayloadBuilder builder() {
        return new BitbucketUpdateRepositoryHostedPropertyValuePayloadBuilder();
    }

    public static BitbucketUpdateRepositoryHostedPropertyValuePayloadBuilder builder(final BitbucketUpdateRepositoryHostedPropertyValuePayload from) {
        return new BitbucketUpdateRepositoryHostedPropertyValuePayloadBuilder()
                .attributes(from.attributes())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketUpdateRepositoryHostedPropertyValuePayloadBuilder attributes(final List<BitbucketApplicationPropertyAttribute> attributes) {
        this.attributes = attributes;
        return this;
    }

    public BitbucketUpdateRepositoryHostedPropertyValuePayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketUpdateRepositoryHostedPropertyValuePayload build() {
        return new BitbucketUpdateRepositoryHostedPropertyValuePayload(attributes, additionalProperties);
    }
}
