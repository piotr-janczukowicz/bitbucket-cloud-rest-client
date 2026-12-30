package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.rejectEmpty;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireUniqueItems;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketWebhookSubscriptionEvent;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketWebhookSubscriptionSubject;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketWebhookSubscriptionSubjectType;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketWebhooksSubscriptionLinks;
import io.github.piotr_janczukowicz.util.ListUtils;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketUpdateRepositoryHookPayload(
        @Nullable String type,
        @Nullable String uuid,
        @Nullable String url,
        @Nullable String description,
        @Nullable BitbucketWebhookSubscriptionSubjectType subjectType,
        @Nullable BitbucketWebhookSubscriptionSubject subject,
        @Nullable Boolean active,
        @Nullable Instant createdAt,
        @Nullable List<BitbucketWebhookSubscriptionEvent> events,
        @Nullable Boolean secretSet,
        @Nullable String secret,
        @Nullable BitbucketWebhooksSubscriptionLinks links,
        @Nullable Boolean skipCertVerification,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    private static final String PARAM_EVENTS = "events";

    private static final Set<String> NAMED_KEYS = Set.of(
            "type",
            "uuid",
            "url",
            "description",
            "subject_type",
            "subject",
            "active",
            "created_at",
            PARAM_EVENTS,
            "secret_set",
            "secret",
            "links",
            "skip_cert_verification");

    public BitbucketUpdateRepositoryHookPayload {
        events = ListUtils.copy(requireUniqueItems(rejectEmpty(events, PARAM_EVENTS), PARAM_EVENTS));
        requireMaxLength(secret, 128, "secret");
        additionalProperties = MapUtils.orEmpty(additionalProperties);
        for (final String key : additionalProperties.keySet()) {
            if (NAMED_KEYS.contains(key)) {
                throw new IllegalArgumentException("additionalProperties must not hold the property " + key);
            }
        }
        additionalProperties = MapUtils.deepCopy(additionalProperties);
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code secret} redacted
     */
    @Override
    public String toString() {
        return "BitbucketUpdateRepositoryHookPayload[type=" + type + ", uuid=" + uuid + ", url=" + url
                + ", description=" + description + ", subjectType=" + subjectType + ", subject=" + subject + ", active="
                + active + ", createdAt=" + createdAt + ", events=" + events + ", secretSet=" + secretSet
                + ", secret=<redacted>, links=" + links + ", skipCertVerification=" + skipCertVerification
                + ", additionalProperties=" + additionalProperties + "]";
    }
}
