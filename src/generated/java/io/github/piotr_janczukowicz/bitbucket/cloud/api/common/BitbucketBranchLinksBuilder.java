package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketBranchLinksBuilder {

    private BitbucketBranchLinksSelf self;
    private BitbucketBranchLinksCommits commits;
    private BitbucketBranchLinksHtml html;

    private BitbucketBranchLinksBuilder() {}

    public static BitbucketBranchLinksBuilder builder() {
        return new BitbucketBranchLinksBuilder();
    }

    public static BitbucketBranchLinksBuilder builder(final BitbucketBranchLinks from) {
        return new BitbucketBranchLinksBuilder()
                .self(from.self())
                .commits(from.commits())
                .html(from.html());
    }

    public BitbucketBranchLinksBuilder self(final BitbucketBranchLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketBranchLinksBuilder commits(final BitbucketBranchLinksCommits commits) {
        this.commits = commits;
        return this;
    }

    public BitbucketBranchLinksBuilder html(final BitbucketBranchLinksHtml html) {
        this.html = html;
        return this;
    }

    public BitbucketBranchLinks build() {
        return new BitbucketBranchLinks(self, commits, html);
    }
}
