package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketMergePullRequestFilterBuilder {

    private Boolean async;

    private BitbucketMergePullRequestFilterBuilder() {}

    public static BitbucketMergePullRequestFilterBuilder builder() {
        return new BitbucketMergePullRequestFilterBuilder();
    }

    public static BitbucketMergePullRequestFilterBuilder builder(final BitbucketMergePullRequestFilter from) {
        return new BitbucketMergePullRequestFilterBuilder()
                .async(from.async());
    }

    public BitbucketMergePullRequestFilterBuilder async(final Boolean async) {
        this.async = async;
        return this;
    }

    public BitbucketMergePullRequestFilter build() {
        return new BitbucketMergePullRequestFilter(async);
    }
}
