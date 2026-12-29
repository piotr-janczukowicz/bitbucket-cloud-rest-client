package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketSearchCodeResponseMatchedFile(
        @Nullable String path,
        @Nullable String name,
        @Nullable String language,
        @Nullable String url,
        @JsonProperty("repositoryId") @Nullable String repositoryId,
        @Nullable String version,
        @Nullable String branchOrTagName,
        @Nullable Boolean isDefaultBranch,
        @Nullable List<BitbucketSearchCodeResponseMatchedFileMatchedChunk> matchedChunks) {}
