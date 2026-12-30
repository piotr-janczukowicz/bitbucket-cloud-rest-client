package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketPullRequestLinks(
        @Nullable BitbucketPullRequestLinksSelf self,
        @Nullable BitbucketPullRequestLinksHtml html,
        @Nullable BitbucketPullRequestLinksCommits commits,
        @Nullable BitbucketPullRequestLinksApprove approve,
        @Nullable BitbucketPullRequestLinksDiff diff,
        @Nullable BitbucketPullRequestLinksDiffStat diffstat,
        @Nullable BitbucketPullRequestLinksComments comments,
        @Nullable BitbucketPullRequestLinksActivity activity,
        @Nullable BitbucketPullRequestLinksMerge merge,
        @Nullable BitbucketPullRequestLinksDecline decline,
        @Nullable BitbucketPullRequestLinksMergeabilityChecks mergeabilityChecks) {}
