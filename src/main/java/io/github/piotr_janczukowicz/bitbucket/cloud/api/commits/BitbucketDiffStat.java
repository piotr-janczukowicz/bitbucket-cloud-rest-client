package io.github.piotr_janczukowicz.bitbucket.cloud.api.commits;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommitFile;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketDiffStat(
        String type,
        @Nullable BitbucketDiffStatStatus status,
        @Nullable Integer linesAdded,
        @Nullable Integer linesRemoved,
        @Nullable BitbucketCommitFile old,
        @JsonProperty("new") @Nullable BitbucketCommitFile newValue,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    public BitbucketDiffStat {
        requireNonNull(type, "type");
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
