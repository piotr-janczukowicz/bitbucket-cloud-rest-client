package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketComment;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCreatePullRequestTaskPayload(
        BitbucketCreatePullRequestTaskContent content,
        @Nullable BitbucketComment comment,
        @Nullable Boolean pending) {
    public BitbucketCreatePullRequestTaskPayload {
        requireNonNull(content, "content");
    }
}
