package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketDeployKeyLinksSelfBuilder {

    private String href;
    private String name;

    private BitbucketDeployKeyLinksSelfBuilder() {}

    public static BitbucketDeployKeyLinksSelfBuilder builder() {
        return new BitbucketDeployKeyLinksSelfBuilder();
    }

    public static BitbucketDeployKeyLinksSelfBuilder builder(final BitbucketDeployKeyLinksSelf from) {
        return new BitbucketDeployKeyLinksSelfBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketDeployKeyLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketDeployKeyLinksSelfBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketDeployKeyLinksSelf build() {
        return new BitbucketDeployKeyLinksSelf(href, name);
    }
}
