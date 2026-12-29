package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequest;
import java.time.Instant;

@Generated
public final class BitbucketPullRequestActivityApprovalBuilder {

    private Instant date;
    private BitbucketPullRequest pullrequest;
    private BitbucketAccount user;

    private BitbucketPullRequestActivityApprovalBuilder() {}

    public static BitbucketPullRequestActivityApprovalBuilder builder() {
        return new BitbucketPullRequestActivityApprovalBuilder();
    }

    public static BitbucketPullRequestActivityApprovalBuilder builder(final BitbucketPullRequestActivityApproval from) {
        return new BitbucketPullRequestActivityApprovalBuilder()
                .date(from.date())
                .pullrequest(from.pullrequest())
                .user(from.user());
    }

    public BitbucketPullRequestActivityApprovalBuilder date(final Instant date) {
        this.date = date;
        return this;
    }

    public BitbucketPullRequestActivityApprovalBuilder pullrequest(final BitbucketPullRequest pullrequest) {
        this.pullrequest = pullrequest;
        return this;
    }

    public BitbucketPullRequestActivityApprovalBuilder user(final BitbucketAccount user) {
        this.user = user;
        return this;
    }

    public BitbucketPullRequestActivityApproval build() {
        return new BitbucketPullRequestActivityApproval(date, pullrequest, user);
    }
}
