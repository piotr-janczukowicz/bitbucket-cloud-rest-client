package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketGroupLinksBuilder {

    private BitbucketGroupLinksSelf self;
    private BitbucketGroupLinksHtml html;

    private BitbucketGroupLinksBuilder() {}

    public static BitbucketGroupLinksBuilder builder() {
        return new BitbucketGroupLinksBuilder();
    }

    public static BitbucketGroupLinksBuilder builder(final BitbucketGroupLinks from) {
        return new BitbucketGroupLinksBuilder()
                .self(from.self())
                .html(from.html());
    }

    public BitbucketGroupLinksBuilder self(final BitbucketGroupLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketGroupLinksBuilder html(final BitbucketGroupLinksHtml html) {
        this.html = html;
        return this;
    }

    public BitbucketGroupLinks build() {
        return new BitbucketGroupLinks(self, html);
    }
}
