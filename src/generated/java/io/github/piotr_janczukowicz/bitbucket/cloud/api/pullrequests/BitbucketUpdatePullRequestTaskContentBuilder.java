package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketUpdatePullRequestTaskContentBuilder {

    private String raw;

    private BitbucketUpdatePullRequestTaskContentBuilder() {}

    public static BitbucketUpdatePullRequestTaskContentBuilder builder() {
        return new BitbucketUpdatePullRequestTaskContentBuilder();
    }

    public static BitbucketUpdatePullRequestTaskContentBuilder builder(final BitbucketUpdatePullRequestTaskContent from) {
        return new BitbucketUpdatePullRequestTaskContentBuilder()
                .raw(from.raw());
    }

    public BitbucketUpdatePullRequestTaskContentBuilder raw(final String raw) {
        this.raw = raw;
        return this;
    }

    public BitbucketUpdatePullRequestTaskContent build() {
        return new BitbucketUpdatePullRequestTaskContent(raw);
    }
}
