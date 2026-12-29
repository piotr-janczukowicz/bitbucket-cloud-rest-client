package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketWebhooksSubscriptionLinksBuilder {

    private BitbucketWebhooksSubscriptionLink self;
    private Map<String, Object> additionalProperties;

    private BitbucketWebhooksSubscriptionLinksBuilder() {}

    public static BitbucketWebhooksSubscriptionLinksBuilder builder() {
        return new BitbucketWebhooksSubscriptionLinksBuilder();
    }

    public static BitbucketWebhooksSubscriptionLinksBuilder builder(final BitbucketWebhooksSubscriptionLinks from) {
        return new BitbucketWebhooksSubscriptionLinksBuilder()
                .self(from.self())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketWebhooksSubscriptionLinksBuilder self(final BitbucketWebhooksSubscriptionLink self) {
        this.self = self;
        return this;
    }

    public BitbucketWebhooksSubscriptionLinksBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketWebhooksSubscriptionLinks build() {
        return new BitbucketWebhooksSubscriptionLinks(self, additionalProperties);
    }
}
