package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketTagLinksBuilder {

    private BitbucketTagLinksSelf self;
    private BitbucketTagLinksCommits commits;
    private BitbucketTagLinksHtml html;

    private BitbucketTagLinksBuilder() {}

    public static BitbucketTagLinksBuilder builder() {
        return new BitbucketTagLinksBuilder();
    }

    public static BitbucketTagLinksBuilder builder(final BitbucketTagLinks from) {
        return new BitbucketTagLinksBuilder()
                .self(from.self())
                .commits(from.commits())
                .html(from.html());
    }

    public BitbucketTagLinksBuilder self(final BitbucketTagLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketTagLinksBuilder commits(final BitbucketTagLinksCommits commits) {
        this.commits = commits;
        return this;
    }

    public BitbucketTagLinksBuilder html(final BitbucketTagLinksHtml html) {
        this.html = html;
        return this;
    }

    public BitbucketTagLinks build() {
        return new BitbucketTagLinks(self, commits, html);
    }
}
