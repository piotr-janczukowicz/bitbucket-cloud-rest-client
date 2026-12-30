package io.github.piotr_janczukowicz.bitbucket.cloud.api.ssh;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketSshAccountKeyLinksSelfBuilder {

    private String href;
    private String name;

    private BitbucketSshAccountKeyLinksSelfBuilder() {}

    public static BitbucketSshAccountKeyLinksSelfBuilder builder() {
        return new BitbucketSshAccountKeyLinksSelfBuilder();
    }

    public static BitbucketSshAccountKeyLinksSelfBuilder builder(final BitbucketSshAccountKeyLinksSelf from) {
        return new BitbucketSshAccountKeyLinksSelfBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketSshAccountKeyLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketSshAccountKeyLinksSelfBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketSshAccountKeyLinksSelf build() {
        return new BitbucketSshAccountKeyLinksSelf(href, name);
    }
}
