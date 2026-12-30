package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketProjectDeployKeyLinksSelfBuilder {

    private String href;
    private String name;

    private BitbucketProjectDeployKeyLinksSelfBuilder() {}

    public static BitbucketProjectDeployKeyLinksSelfBuilder builder() {
        return new BitbucketProjectDeployKeyLinksSelfBuilder();
    }

    public static BitbucketProjectDeployKeyLinksSelfBuilder builder(final BitbucketProjectDeployKeyLinksSelf from) {
        return new BitbucketProjectDeployKeyLinksSelfBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketProjectDeployKeyLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketProjectDeployKeyLinksSelfBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketProjectDeployKeyLinksSelf build() {
        return new BitbucketProjectDeployKeyLinksSelf(href, name);
    }
}
