package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketPullRequestRenderedBuilder {

    private BitbucketPullRequestRenderedTitle title;
    private BitbucketPullRequestRenderedDescription description;
    private BitbucketPullRequestRenderedReason reason;

    private BitbucketPullRequestRenderedBuilder() {}

    public static BitbucketPullRequestRenderedBuilder builder() {
        return new BitbucketPullRequestRenderedBuilder();
    }

    public static BitbucketPullRequestRenderedBuilder builder(final BitbucketPullRequestRendered from) {
        return new BitbucketPullRequestRenderedBuilder()
                .title(from.title())
                .description(from.description())
                .reason(from.reason());
    }

    public BitbucketPullRequestRenderedBuilder title(final BitbucketPullRequestRenderedTitle title) {
        this.title = title;
        return this;
    }

    public BitbucketPullRequestRenderedBuilder description(final BitbucketPullRequestRenderedDescription description) {
        this.description = description;
        return this;
    }

    public BitbucketPullRequestRenderedBuilder reason(final BitbucketPullRequestRenderedReason reason) {
        this.reason = reason;
        return this;
    }

    public BitbucketPullRequestRendered build() {
        return new BitbucketPullRequestRendered(title, description, reason);
    }
}
