package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketComment;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketPullRequestCommentTask(
        @Nullable Long id,
        Instant createdOn,
        Instant updatedOn,
        BitbucketPullRequestCommentTaskState state,
        BitbucketPullRequestCommentTaskContent content,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable BitbucketAccount creator,
        @Nullable Boolean pending,
        @Nullable Instant resolvedOn,
        @Nullable BitbucketAccount resolvedBy,
        @Nullable BitbucketPullRequestCommentTaskLinks links,
        @Nullable BitbucketComment comment) {
    public BitbucketPullRequestCommentTask {
        requireNonNull(createdOn, "createdOn");
        requireNonNull(updatedOn, "updatedOn");
        requireNonNull(state, "state");
        requireNonNull(content, "content");
    }
}
