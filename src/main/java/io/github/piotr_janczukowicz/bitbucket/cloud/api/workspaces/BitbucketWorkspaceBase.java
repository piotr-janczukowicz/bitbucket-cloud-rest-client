package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketWorkspaceBase(
        @Nullable String type,
        @Nullable BitbucketWorkspaceBaseLinks links,
        @Nullable String uuid,
        @Nullable String slug,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    public BitbucketWorkspaceBase {
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
