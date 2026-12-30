package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketDeployKeyLinksBuilder {

    private BitbucketDeployKeyLinksSelf self;

    private BitbucketDeployKeyLinksBuilder() {}

    public static BitbucketDeployKeyLinksBuilder builder() {
        return new BitbucketDeployKeyLinksBuilder();
    }

    public static BitbucketDeployKeyLinksBuilder builder(final BitbucketDeployKeyLinks from) {
        return new BitbucketDeployKeyLinksBuilder()
                .self(from.self());
    }

    public BitbucketDeployKeyLinksBuilder self(final BitbucketDeployKeyLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketDeployKeyLinks build() {
        return new BitbucketDeployKeyLinks(self);
    }
}
