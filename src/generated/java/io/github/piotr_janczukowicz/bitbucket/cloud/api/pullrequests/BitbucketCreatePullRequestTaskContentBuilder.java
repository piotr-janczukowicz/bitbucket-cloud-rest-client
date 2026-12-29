package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCreatePullRequestTaskContentBuilder {

    private String raw;

    private BitbucketCreatePullRequestTaskContentBuilder() {}

    public static BitbucketCreatePullRequestTaskContentBuilder builder() {
        return new BitbucketCreatePullRequestTaskContentBuilder();
    }

    public static BitbucketCreatePullRequestTaskContentBuilder builder(final BitbucketCreatePullRequestTaskContent from) {
        return new BitbucketCreatePullRequestTaskContentBuilder()
                .raw(from.raw());
    }

    public BitbucketCreatePullRequestTaskContentBuilder raw(final String raw) {
        this.raw = raw;
        return this;
    }

    public BitbucketCreatePullRequestTaskContent build() {
        return new BitbucketCreatePullRequestTaskContent(raw);
    }
}
