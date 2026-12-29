package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketSearchCodeResponseMatchedFileMatchedChunkLineRange(
        @Nullable Integer start, @Nullable Integer end) {}
