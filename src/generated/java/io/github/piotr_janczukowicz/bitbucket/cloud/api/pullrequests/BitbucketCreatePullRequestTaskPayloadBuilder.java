package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketComment;

@Generated
public final class BitbucketCreatePullRequestTaskPayloadBuilder {

    private BitbucketCreatePullRequestTaskContent content;
    private BitbucketComment comment;
    private Boolean pending;

    private BitbucketCreatePullRequestTaskPayloadBuilder() {}

    public static BitbucketCreatePullRequestTaskPayloadBuilder builder() {
        return new BitbucketCreatePullRequestTaskPayloadBuilder();
    }

    public static BitbucketCreatePullRequestTaskPayloadBuilder builder(final BitbucketCreatePullRequestTaskPayload from) {
        return new BitbucketCreatePullRequestTaskPayloadBuilder()
                .content(from.content())
                .comment(from.comment())
                .pending(from.pending());
    }

    public BitbucketCreatePullRequestTaskPayloadBuilder content(final BitbucketCreatePullRequestTaskContent content) {
        this.content = content;
        return this;
    }

    public BitbucketCreatePullRequestTaskPayloadBuilder comment(final BitbucketComment comment) {
        this.comment = comment;
        return this;
    }

    public BitbucketCreatePullRequestTaskPayloadBuilder pending(final Boolean pending) {
        this.pending = pending;
        return this;
    }

    public BitbucketCreatePullRequestTaskPayload build() {
        return new BitbucketCreatePullRequestTaskPayload(content, comment, pending);
    }
}
