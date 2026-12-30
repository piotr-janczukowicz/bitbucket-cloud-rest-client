package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketPaginatedWebhookSubscriptionsBuilder {

    private List<BitbucketWebhookSubscription> values;
    private Integer pagelen;
    private String next;

    private BitbucketPaginatedWebhookSubscriptionsBuilder() {}

    public static BitbucketPaginatedWebhookSubscriptionsBuilder builder() {
        return new BitbucketPaginatedWebhookSubscriptionsBuilder();
    }

    public static BitbucketPaginatedWebhookSubscriptionsBuilder builder(final BitbucketPaginatedWebhookSubscriptions from) {
        return new BitbucketPaginatedWebhookSubscriptionsBuilder()
                .values(from.values())
                .pagelen(from.pagelen())
                .next(from.next());
    }

    public BitbucketPaginatedWebhookSubscriptionsBuilder values(final List<BitbucketWebhookSubscription> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedWebhookSubscriptionsBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedWebhookSubscriptionsBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedWebhookSubscriptions build() {
        return new BitbucketPaginatedWebhookSubscriptions(values, pagelen, next);
    }
}
