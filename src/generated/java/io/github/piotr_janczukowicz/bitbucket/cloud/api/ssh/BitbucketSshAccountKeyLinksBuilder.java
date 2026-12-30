package io.github.piotr_janczukowicz.bitbucket.cloud.api.ssh;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketSshAccountKeyLinksBuilder {

    private BitbucketSshAccountKeyLinksSelf self;

    private BitbucketSshAccountKeyLinksBuilder() {}

    public static BitbucketSshAccountKeyLinksBuilder builder() {
        return new BitbucketSshAccountKeyLinksBuilder();
    }

    public static BitbucketSshAccountKeyLinksBuilder builder(final BitbucketSshAccountKeyLinks from) {
        return new BitbucketSshAccountKeyLinksBuilder()
                .self(from.self());
    }

    public BitbucketSshAccountKeyLinksBuilder self(final BitbucketSshAccountKeyLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketSshAccountKeyLinks build() {
        return new BitbucketSshAccountKeyLinks(self);
    }
}
