package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCommitCommentLinksSelfBuilder {

    private String href;
    private String name;

    private BitbucketCommitCommentLinksSelfBuilder() {}

    public static BitbucketCommitCommentLinksSelfBuilder builder() {
        return new BitbucketCommitCommentLinksSelfBuilder();
    }

    public static BitbucketCommitCommentLinksSelfBuilder builder(final BitbucketCommitCommentLinksSelf from) {
        return new BitbucketCommitCommentLinksSelfBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCommitCommentLinksSelfBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCommitCommentLinksSelfBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCommitCommentLinksSelf build() {
        return new BitbucketCommitCommentLinksSelf(href, name);
    }
}
