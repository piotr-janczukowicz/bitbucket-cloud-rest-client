package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireBetween;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireUniqueItems;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketPaginatedWebhookSubscriptions(
        @Nullable List<BitbucketWebhookSubscription> values,
        @Nullable Integer pagelen,
        @Nullable String next) {
    public BitbucketPaginatedWebhookSubscriptions {
        requireUniqueItems(values, "values");
        requireBetween(pagelen, 1, 100, "pagelen");
    }
}
