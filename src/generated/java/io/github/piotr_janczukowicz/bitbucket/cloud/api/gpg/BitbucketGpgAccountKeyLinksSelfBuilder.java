package io.github.piotr_janczukowicz.bitbucket.cloud.api.gpg;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketGpgAccountKeyLinksSelfBuilder {

    private String href;
    private String name;

    private BitbucketGpgAccountKeyLinksSelfBuilder() {}

    public static BitbucketGpgAccountKeyLinksSelfBuilder builder() {
        return new BitbucketGpgAccountKeyLinksSelfBuilder();
    }

    public static BitbucketGpgAccountKeyLinksSelfBuilder builder(final BitbucketGpgAccountKeyLinksSelf from) {
        return new BitbucketGpgAccountKeyLinksSelfBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketGpgAccountKeyLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketGpgAccountKeyLinksSelfBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketGpgAccountKeyLinksSelf build() {
        return new BitbucketGpgAccountKeyLinksSelf(href, name);
    }
}
