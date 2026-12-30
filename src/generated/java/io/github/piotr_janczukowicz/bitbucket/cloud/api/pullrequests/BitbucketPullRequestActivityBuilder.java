package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequest;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequestComment;

@Generated
public final class BitbucketPullRequestActivityBuilder {

    private BitbucketPullRequestComment comment;
    private BitbucketPullRequestActivityUpdate update;
    private BitbucketPullRequestActivityApproval approval;
    private BitbucketPullRequest pullRequest;

    private BitbucketPullRequestActivityBuilder() {}

    public static BitbucketPullRequestActivityBuilder builder() {
        return new BitbucketPullRequestActivityBuilder();
    }

    public static BitbucketPullRequestActivityBuilder builder(final BitbucketPullRequestActivity from) {
        return new BitbucketPullRequestActivityBuilder()
                .comment(from.comment())
                .update(from.update())
                .approval(from.approval())
                .pullRequest(from.pullRequest());
    }

    public BitbucketPullRequestActivityBuilder comment(final BitbucketPullRequestComment comment) {
        this.comment = comment;
        return this;
    }

    public BitbucketPullRequestActivityBuilder update(final BitbucketPullRequestActivityUpdate update) {
        this.update = update;
        return this;
    }

    public BitbucketPullRequestActivityBuilder approval(final BitbucketPullRequestActivityApproval approval) {
        this.approval = approval;
        return this;
    }

    public BitbucketPullRequestActivityBuilder pullRequest(final BitbucketPullRequest pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public BitbucketPullRequestActivity build() {
        return new BitbucketPullRequestActivity(comment, update, approval, pullRequest);
    }
}
