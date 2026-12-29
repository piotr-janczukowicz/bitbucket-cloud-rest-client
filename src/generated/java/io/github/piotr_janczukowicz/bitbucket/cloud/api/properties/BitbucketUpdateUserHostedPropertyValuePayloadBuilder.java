package io.github.piotr_janczukowicz.bitbucket.cloud.api.properties;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketUpdateUserHostedPropertyValuePayloadBuilder {

    private List<BitbucketApplicationPropertyAttribute> attributes;
    private Map<String, Object> additionalProperties;

    private BitbucketUpdateUserHostedPropertyValuePayloadBuilder() {}

    public static BitbucketUpdateUserHostedPropertyValuePayloadBuilder builder() {
        return new BitbucketUpdateUserHostedPropertyValuePayloadBuilder();
    }

    public static BitbucketUpdateUserHostedPropertyValuePayloadBuilder builder(final BitbucketUpdateUserHostedPropertyValuePayload from) {
        return new BitbucketUpdateUserHostedPropertyValuePayloadBuilder()
                .attributes(from.attributes())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketUpdateUserHostedPropertyValuePayloadBuilder attributes(final List<BitbucketApplicationPropertyAttribute> attributes) {
        this.attributes = attributes;
        return this;
    }

    public BitbucketUpdateUserHostedPropertyValuePayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketUpdateUserHostedPropertyValuePayload build() {
        return new BitbucketUpdateUserHostedPropertyValuePayload(attributes, additionalProperties);
    }
}
