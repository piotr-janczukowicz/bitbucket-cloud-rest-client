package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCommitCommentLinksHtmlBuilder {

    private String href;
    private String name;

    private BitbucketCommitCommentLinksHtmlBuilder() {}

    public static BitbucketCommitCommentLinksHtmlBuilder builder() {
        return new BitbucketCommitCommentLinksHtmlBuilder();
    }

    public static BitbucketCommitCommentLinksHtmlBuilder builder(final BitbucketCommitCommentLinksHtml from) {
        return new BitbucketCommitCommentLinksHtmlBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketCommitCommentLinksHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketCommitCommentLinksHtmlBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCommitCommentLinksHtml build() {
        return new BitbucketCommitCommentLinksHtml(href, name);
    }
}
