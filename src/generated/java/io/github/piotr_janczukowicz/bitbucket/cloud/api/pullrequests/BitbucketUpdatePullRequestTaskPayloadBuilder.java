package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketUpdatePullRequestTaskPayloadBuilder {

    private BitbucketUpdatePullRequestTaskContent content;
    private BitbucketUpdatePullRequestTaskState state;

    private BitbucketUpdatePullRequestTaskPayloadBuilder() {}

    public static BitbucketUpdatePullRequestTaskPayloadBuilder builder() {
        return new BitbucketUpdatePullRequestTaskPayloadBuilder();
    }

    public static BitbucketUpdatePullRequestTaskPayloadBuilder builder(final BitbucketUpdatePullRequestTaskPayload from) {
        return new BitbucketUpdatePullRequestTaskPayloadBuilder()
                .content(from.content())
                .state(from.state());
    }

    public BitbucketUpdatePullRequestTaskPayloadBuilder content(final BitbucketUpdatePullRequestTaskContent content) {
        this.content = content;
        return this;
    }

    public BitbucketUpdatePullRequestTaskPayloadBuilder state(final BitbucketUpdatePullRequestTaskState state) {
        this.state = state;
        return this;
    }

    public BitbucketUpdatePullRequestTaskPayload build() {
        return new BitbucketUpdatePullRequestTaskPayload(content, state);
    }
}
