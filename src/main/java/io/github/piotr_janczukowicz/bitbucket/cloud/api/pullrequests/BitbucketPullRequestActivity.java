package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequest;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequestComment;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketPullRequestActivity(
        @Nullable BitbucketPullRequestComment comment,
        @Nullable BitbucketPullRequestActivityUpdate update,
        @Nullable BitbucketPullRequestActivityApproval approval,
        @Nullable BitbucketPullRequest pullRequest) {}
