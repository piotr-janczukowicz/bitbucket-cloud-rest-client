package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPipelinesLinksSectionHrefBuilder {

    private String type;
    private String href;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelinesLinksSectionHrefBuilder() {}

    public static BitbucketPipelinesLinksSectionHrefBuilder builder() {
        return new BitbucketPipelinesLinksSectionHrefBuilder();
    }

    public static BitbucketPipelinesLinksSectionHrefBuilder builder(final BitbucketPipelinesLinksSectionHref from) {
        return new BitbucketPipelinesLinksSectionHrefBuilder()
                .type(from.type())
                .href(from.href())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelinesLinksSectionHrefBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelinesLinksSectionHrefBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketPipelinesLinksSectionHrefBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelinesLinksSectionHref build() {
        return new BitbucketPipelinesLinksSectionHref(type, href, additionalProperties);
    }
}
