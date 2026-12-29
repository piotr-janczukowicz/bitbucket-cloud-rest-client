package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCommitCommentContentBuilder {

    private String raw;
    private BitbucketCommitCommentContentMarkup markup;
    private String html;

    private BitbucketCommitCommentContentBuilder() {}

    public static BitbucketCommitCommentContentBuilder builder() {
        return new BitbucketCommitCommentContentBuilder();
    }

    public static BitbucketCommitCommentContentBuilder builder(final BitbucketCommitCommentContent from) {
        return new BitbucketCommitCommentContentBuilder()
                .raw(from.raw())
                .markup(from.markup())
                .html(from.html());
    }

    public BitbucketCommitCommentContentBuilder raw(final String raw) {
        this.raw = raw;
        return this;
    }

    public BitbucketCommitCommentContentBuilder markup(final BitbucketCommitCommentContentMarkup markup) {
        this.markup = markup;
        return this;
    }

    public BitbucketCommitCommentContentBuilder html(final String html) {
        this.html = html;
        return this;
    }

    public BitbucketCommitCommentContent build() {
        return new BitbucketCommitCommentContent(raw, markup, html);
    }
}
