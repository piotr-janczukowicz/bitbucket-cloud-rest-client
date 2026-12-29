package io.github.piotr_janczukowicz.bitbucket.cloud.api.properties;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketApplicationPropertyBuilder {

    private List<BitbucketApplicationPropertyAttribute> attributes;
    private Map<String, Object> additionalProperties;

    private BitbucketApplicationPropertyBuilder() {}

    public static BitbucketApplicationPropertyBuilder builder() {
        return new BitbucketApplicationPropertyBuilder();
    }

    public static BitbucketApplicationPropertyBuilder builder(final BitbucketApplicationProperty from) {
        return new BitbucketApplicationPropertyBuilder()
                .attributes(from.attributes())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketApplicationPropertyBuilder attributes(final List<BitbucketApplicationPropertyAttribute> attributes) {
        this.attributes = attributes;
        return this;
    }

    public BitbucketApplicationPropertyBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketApplicationProperty build() {
        return new BitbucketApplicationProperty(attributes, additionalProperties);
    }
}
