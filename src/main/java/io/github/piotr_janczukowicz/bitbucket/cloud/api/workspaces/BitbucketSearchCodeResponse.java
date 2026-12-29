package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketSearchCodeResponse(
        @Nullable String id,
        @Nullable BitbucketSearchCodeResponsePagination pagination,
        @Nullable List<BitbucketSearchCodeResponseRepository> repositories,
        @Nullable List<BitbucketSearchCodeResponseMatchedFile> matchedFiles,
        @Nullable BitbucketSearchCodeResponseMetadata metadata) {}
