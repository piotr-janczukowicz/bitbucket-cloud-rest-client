package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCommitCommentLinksCodeBuilder {

    private String href;
    private String name;

    private BitbucketCommitCommentLinksCodeBuilder() {}

    public static BitbucketCommitCommentLinksCodeBuilder builder() {
        return new BitbucketCommitCommentLinksCodeBuilder();
    }

    public static BitbucketCommitCommentLinksCodeBuilder builder(final BitbucketCommitCommentLinksCode from) {
        return new BitbucketCommitCommentLinksCodeBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCommitCommentLinksCodeBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCommitCommentLinksCodeBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCommitCommentLinksCode build() {
        return new BitbucketCommitCommentLinksCode(href, name);
    }
}
