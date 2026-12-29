package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketSearchCodeResponseMatchedFileMatchedChunk(
        @Nullable String sourceCode,
        @Nullable BitbucketSearchCodeResponseMatchedFileMatchedChunkLineRange lineRange,
        @Nullable List<Integer> matchedLineNumbers,
        @Nullable List<List<Integer>> matchedRanges) {}
