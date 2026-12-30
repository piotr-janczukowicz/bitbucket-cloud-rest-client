package io.github.piotr_janczukowicz.bitbucket.cloud.api.reports;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireAtLeast;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.time.Instant;
import java.util.Map;
import java.util.Set;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCreateOrUpdateAnnotationPayload(
        @Nullable String type,
        @Nullable String externalId,
        @Nullable String uuid,
        @Nullable BitbucketReportAnnotationType annotationType,
        @Nullable String path,
        @Nullable Integer line,
        @Nullable String summary,
        @Nullable String details,
        @Nullable BitbucketReportAnnotationResult result,
        @Nullable BitbucketReportAnnotationSeverity severity,
        @Nullable String link,
        @Nullable Instant createdOn,
        @Nullable Instant updatedOn,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    private static final Set<String> NAMED_KEYS = Set.of(
            "type",
            "external_id",
            "uuid",
            "annotation_type",
            "path",
            "line",
            "summary",
            "details",
            "result",
            "severity",
            "link",
            "created_on",
            "updated_on");

    public BitbucketCreateOrUpdateAnnotationPayload {
        requireAtLeast(line, 0, "line");
        additionalProperties = MapUtils.orEmpty(additionalProperties);
        for (final String key : additionalProperties.keySet()) {
            if (NAMED_KEYS.contains(key)) {
                throw new IllegalArgumentException("additionalProperties must not hold the property " + key);
            }
        }
        additionalProperties = MapUtils.deepCopy(additionalProperties);
    }
}
