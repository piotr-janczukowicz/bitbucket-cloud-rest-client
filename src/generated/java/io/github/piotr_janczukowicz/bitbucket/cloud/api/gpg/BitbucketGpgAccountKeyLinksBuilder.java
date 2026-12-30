package io.github.piotr_janczukowicz.bitbucket.cloud.api.gpg;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketGpgAccountKeyLinksBuilder {

    private BitbucketGpgAccountKeyLinksSelf self;

    private BitbucketGpgAccountKeyLinksBuilder() {}

    public static BitbucketGpgAccountKeyLinksBuilder builder() {
        return new BitbucketGpgAccountKeyLinksBuilder();
    }

    public static BitbucketGpgAccountKeyLinksBuilder builder(final BitbucketGpgAccountKeyLinks from) {
        return new BitbucketGpgAccountKeyLinksBuilder()
                .self(from.self());
    }

    public BitbucketGpgAccountKeyLinksBuilder self(final BitbucketGpgAccountKeyLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketGpgAccountKeyLinks build() {
        return new BitbucketGpgAccountKeyLinks(self);
    }
}
