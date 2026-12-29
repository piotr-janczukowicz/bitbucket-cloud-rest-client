package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketLink;

@Generated
public final class BitbucketGetMergeTaskStatusForPullRequestResponseLinksBuilder {

    private BitbucketLink self;

    private BitbucketGetMergeTaskStatusForPullRequestResponseLinksBuilder() {}

    public static BitbucketGetMergeTaskStatusForPullRequestResponseLinksBuilder builder() {
        return new BitbucketGetMergeTaskStatusForPullRequestResponseLinksBuilder();
    }

    public static BitbucketGetMergeTaskStatusForPullRequestResponseLinksBuilder builder(final BitbucketGetMergeTaskStatusForPullRequestResponseLinks from) {
        return new BitbucketGetMergeTaskStatusForPullRequestResponseLinksBuilder()
                .self(from.self());
    }

    public BitbucketGetMergeTaskStatusForPullRequestResponseLinksBuilder self(final BitbucketLink self) {
        this.self = self;
        return this;
    }

    public BitbucketGetMergeTaskStatusForPullRequestResponseLinks build() {
        return new BitbucketGetMergeTaskStatusForPullRequestResponseLinks(self);
    }
}
