package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireAtLeast;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketPullRequestCommentInline(
        @Nullable Integer from,
        @Nullable Integer to,
        @Nullable Integer startFrom,
        @Nullable Integer startTo,
        @Nullable String path) {
    public BitbucketPullRequestCommentInline {
        requireAtLeast(from, 1, "from");
        requireAtLeast(to, 1, "to");
        requireAtLeast(startFrom, 1, "startFrom");
        requireAtLeast(startTo, 1, "startTo");
    }
}
