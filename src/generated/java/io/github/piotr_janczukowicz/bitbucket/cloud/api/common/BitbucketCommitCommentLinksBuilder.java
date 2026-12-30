package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCommitCommentLinksBuilder {

    private BitbucketCommitCommentLinksSelf self;
    private BitbucketCommitCommentLinksHtml html;
    private BitbucketCommitCommentLinksCode code;

    private BitbucketCommitCommentLinksBuilder() {}

    public static BitbucketCommitCommentLinksBuilder builder() {
        return new BitbucketCommitCommentLinksBuilder();
    }

    public static BitbucketCommitCommentLinksBuilder builder(final BitbucketCommitCommentLinks from) {
        return new BitbucketCommitCommentLinksBuilder()
                .self(from.self())
                .html(from.html())
                .code(from.code());
    }

    public BitbucketCommitCommentLinksBuilder self(final BitbucketCommitCommentLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketCommitCommentLinksBuilder html(final BitbucketCommitCommentLinksHtml html) {
        this.html = html;
        return this;
    }

    public BitbucketCommitCommentLinksBuilder code(final BitbucketCommitCommentLinksCode code) {
        this.code = code;
        return this;
    }

    public BitbucketCommitCommentLinks build() {
        return new BitbucketCommitCommentLinks(self, html, code);
    }
}
