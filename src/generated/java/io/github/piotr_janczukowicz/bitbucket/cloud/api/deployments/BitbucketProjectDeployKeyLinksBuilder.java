package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketProjectDeployKeyLinksBuilder {

    private BitbucketProjectDeployKeyLinksSelf self;

    private BitbucketProjectDeployKeyLinksBuilder() {}

    public static BitbucketProjectDeployKeyLinksBuilder builder() {
        return new BitbucketProjectDeployKeyLinksBuilder();
    }

    public static BitbucketProjectDeployKeyLinksBuilder builder(final BitbucketProjectDeployKeyLinks from) {
        return new BitbucketProjectDeployKeyLinksBuilder()
                .self(from.self());
    }

    public BitbucketProjectDeployKeyLinksBuilder self(final BitbucketProjectDeployKeyLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketProjectDeployKeyLinks build() {
        return new BitbucketProjectDeployKeyLinks(self);
    }
}
