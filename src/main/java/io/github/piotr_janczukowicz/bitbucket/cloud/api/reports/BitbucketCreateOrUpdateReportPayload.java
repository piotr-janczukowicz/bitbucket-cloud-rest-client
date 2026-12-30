package io.github.piotr_janczukowicz.bitbucket.cloud.api.reports;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCreateOrUpdateReportPayload(
        @Nullable String type,
        @Nullable String uuid,
        @Nullable String title,
        @Nullable String details,
        @Nullable String externalId,
        @Nullable String reporter,
        @Nullable String link,
        @Nullable Boolean remoteLinkEnabled,
        @Nullable String logoUrl,
        @Nullable BitbucketReportType reportType,
        @Nullable BitbucketReportResult result,
        @Nullable List<BitbucketReportData> data,
        @Nullable Instant createdOn,
        @Nullable Instant updatedOn,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    private static final Set<String> NAMED_KEYS = Set.of(
            "type",
            "uuid",
            "title",
            "details",
            "external_id",
            "reporter",
            "link",
            "remote_link_enabled",
            "logo_url",
            "report_type",
            "result",
            "data",
            "created_on",
            "updated_on");

    public BitbucketCreateOrUpdateReportPayload {
        data = ListUtils.copy(data);
        additionalProperties = MapUtils.orEmpty(additionalProperties);
        for (final String key : additionalProperties.keySet()) {
            if (NAMED_KEYS.contains(key)) {
                throw new IllegalArgumentException("additionalProperties must not hold the property " + key);
            }
        }
        additionalProperties = MapUtils.deepCopy(additionalProperties);
    }
}
