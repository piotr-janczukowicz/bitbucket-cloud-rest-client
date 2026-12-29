package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireAtLeast;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketListPipelinesForRepositoryFilter(
        @JsonProperty("creator.uuid") @Nullable String creatorUuid,
        @JsonProperty("target.ref_type") @Nullable BitbucketListPipelinesForRepositoryTargetRefType targetRefType,
        @JsonProperty("target.ref_name") @Nullable String targetRefName,
        @JsonProperty("target.branch") @Nullable String targetBranch,
        @JsonProperty("target.commit.hash") @Nullable String targetCommitHash,
        @JsonProperty("target.selector.pattern") @Nullable String targetSelectorPattern,

        @JsonProperty("target.selector.type") @Nullable BitbucketListPipelinesForRepositoryTargetSelectorType targetSelectorType,

        @Nullable Instant createdOn,
        @Nullable BitbucketListPipelinesForRepositoryTriggerType triggerType,
        @Nullable BitbucketListPipelinesForRepositoryStatus status,
        @Nullable BitbucketListPipelinesForRepositorySort sort,
        @Nullable Integer page) {
    public BitbucketListPipelinesForRepositoryFilter {
        requireAtLeast(page, 1, "page");
    }

    public static BitbucketListPipelinesForRepositoryFilter empty() {
        return BitbucketListPipelinesForRepositoryFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("creator.uuid", creatorUuid)
                .value("target.ref_type", targetRefType, BitbucketListPipelinesForRepositoryTargetRefType::value)
                .text("target.ref_name", targetRefName)
                .text("target.branch", targetBranch)
                .text("target.commit.hash", targetCommitHash)
                .text("target.selector.pattern", targetSelectorPattern)
                .value(
                        "target.selector.type",
                        targetSelectorType,
                        BitbucketListPipelinesForRepositoryTargetSelectorType::value)
                .value("created_on", createdOn)
                .value("trigger_type", triggerType, BitbucketListPipelinesForRepositoryTriggerType::value)
                .value("status", status, BitbucketListPipelinesForRepositoryStatus::value)
                .value("sort", sort, BitbucketListPipelinesForRepositorySort::value)
                .value("page", page)
                .build();
    }
}
