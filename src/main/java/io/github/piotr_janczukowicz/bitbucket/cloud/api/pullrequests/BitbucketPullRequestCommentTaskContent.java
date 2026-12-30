package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketPullRequestCommentTaskContent(
        @Nullable String raw,
        @Nullable BitbucketPullRequestCommentTaskContentMarkup markup,
        @Nullable String html) {}
