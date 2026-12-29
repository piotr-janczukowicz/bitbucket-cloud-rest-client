package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireBetween;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketSearchCodeConfig(
        @Nullable Integer maxResults, @Nullable BitbucketSearchCodeConfigSearchMode searchMode) {
    public BitbucketSearchCodeConfig {
        requireBetween(maxResults, 1, 100, "maxResults");
    }
}
