package io.github.piotr_janczukowicz.bitbucket.cloud.api.reports;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketReportDataValueLinkBuilder {

    private String text;
    private String href;

    private BitbucketReportDataValueLinkBuilder() {}

    public static BitbucketReportDataValueLinkBuilder builder() {
        return new BitbucketReportDataValueLinkBuilder();
    }

    public static BitbucketReportDataValueLinkBuilder builder(final BitbucketReportDataValueLink from) {
        return new BitbucketReportDataValueLinkBuilder()
                .text(from.text())
                .href(from.href());
    }

    public BitbucketReportDataValueLinkBuilder text(final String text) {
        this.text = text;
        return this;
    }

    public BitbucketReportDataValueLinkBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketReportDataValueLink build() {
        return new BitbucketReportDataValueLink(text, href);
    }
}
