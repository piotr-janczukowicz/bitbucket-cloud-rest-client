package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketWebhooksSubscriptionLinkBuilder {

    private String href;

    private BitbucketWebhooksSubscriptionLinkBuilder() {}

    public static BitbucketWebhooksSubscriptionLinkBuilder builder() {
        return new BitbucketWebhooksSubscriptionLinkBuilder();
    }

    public static BitbucketWebhooksSubscriptionLinkBuilder builder(final BitbucketWebhooksSubscriptionLink from) {
        return new BitbucketWebhooksSubscriptionLinkBuilder()
                .href(from.href());
    }

    public BitbucketWebhooksSubscriptionLinkBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketWebhooksSubscriptionLink build() {
        return new BitbucketWebhooksSubscriptionLink(href);
    }
}
