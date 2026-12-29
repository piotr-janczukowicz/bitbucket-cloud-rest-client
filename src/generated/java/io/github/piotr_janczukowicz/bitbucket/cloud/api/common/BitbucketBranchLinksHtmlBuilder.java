package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketBranchLinksHtmlBuilder {

    private String href;
    private String name;

    private BitbucketBranchLinksHtmlBuilder() {}

    public static BitbucketBranchLinksHtmlBuilder builder() {
        return new BitbucketBranchLinksHtmlBuilder();
    }

    public static BitbucketBranchLinksHtmlBuilder builder(final BitbucketBranchLinksHtml from) {
        return new BitbucketBranchLinksHtmlBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketBranchLinksHtmlBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketBranchLinksHtmlBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketBranchLinksHtml build() {
        return new BitbucketBranchLinksHtml(href, name);
    }
}
