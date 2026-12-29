package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketPullRequestLinksBuilder {

    private BitbucketPullRequestLinksSelf self;
    private BitbucketPullRequestLinksHtml html;
    private BitbucketPullRequestLinksCommits commits;
    private BitbucketPullRequestLinksApprove approve;
    private BitbucketPullRequestLinksDiff diff;
    private BitbucketPullRequestLinksDiffStat diffstat;
    private BitbucketPullRequestLinksComments comments;
    private BitbucketPullRequestLinksActivity activity;
    private BitbucketPullRequestLinksMerge merge;
    private BitbucketPullRequestLinksDecline decline;
    private BitbucketPullRequestLinksMergeabilityChecks mergeabilityChecks;

    private BitbucketPullRequestLinksBuilder() {}

    public static BitbucketPullRequestLinksBuilder builder() {
        return new BitbucketPullRequestLinksBuilder();
    }

    public static BitbucketPullRequestLinksBuilder builder(final BitbucketPullRequestLinks from) {
        return new BitbucketPullRequestLinksBuilder()
                .self(from.self())
                .html(from.html())
                .commits(from.commits())
                .approve(from.approve())
                .diff(from.diff())
                .diffstat(from.diffstat())
                .comments(from.comments())
                .activity(from.activity())
                .merge(from.merge())
                .decline(from.decline())
                .mergeabilityChecks(from.mergeabilityChecks());
    }

    public BitbucketPullRequestLinksBuilder self(final BitbucketPullRequestLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketPullRequestLinksBuilder html(final BitbucketPullRequestLinksHtml html) {
        this.html = html;
        return this;
    }

    public BitbucketPullRequestLinksBuilder commits(final BitbucketPullRequestLinksCommits commits) {
        this.commits = commits;
        return this;
    }

    public BitbucketPullRequestLinksBuilder approve(final BitbucketPullRequestLinksApprove approve) {
        this.approve = approve;
        return this;
    }

    public BitbucketPullRequestLinksBuilder diff(final BitbucketPullRequestLinksDiff diff) {
        this.diff = diff;
        return this;
    }

    public BitbucketPullRequestLinksBuilder diffstat(final BitbucketPullRequestLinksDiffStat diffstat) {
        this.diffstat = diffstat;
        return this;
    }

    public BitbucketPullRequestLinksBuilder comments(final BitbucketPullRequestLinksComments comments) {
        this.comments = comments;
        return this;
    }

    public BitbucketPullRequestLinksBuilder activity(final BitbucketPullRequestLinksActivity activity) {
        this.activity = activity;
        return this;
    }

    public BitbucketPullRequestLinksBuilder merge(final BitbucketPullRequestLinksMerge merge) {
        this.merge = merge;
        return this;
    }

    public BitbucketPullRequestLinksBuilder decline(final BitbucketPullRequestLinksDecline decline) {
        this.decline = decline;
        return this;
    }

    public BitbucketPullRequestLinksBuilder mergeabilityChecks(final BitbucketPullRequestLinksMergeabilityChecks mergeabilityChecks) {
        this.mergeabilityChecks = mergeabilityChecks;
        return this;
    }

    public BitbucketPullRequestLinks build() {
        return new BitbucketPullRequestLinks(self, html, commits, approve, diff, diffstat, comments, activity, merge, decline, mergeabilityChecks);
    }
}
