package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCommitFile(
        @Nullable String type,
        @Nullable String path,
        @Nullable BitbucketCommit commit,
        @Nullable List<BitbucketCommitFileAttribute> attributes,
        @Nullable String escapedPath,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    public BitbucketCommitFile {
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
