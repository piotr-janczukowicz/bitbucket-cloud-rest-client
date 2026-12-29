package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPipelinesPipelineLinksBuilder {

    private String type;
    private BitbucketPipelinesLinksSectionHref self;
    private BitbucketPipelinesLinksSectionHref steps;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelinesPipelineLinksBuilder() {}

    public static BitbucketPipelinesPipelineLinksBuilder builder() {
        return new BitbucketPipelinesPipelineLinksBuilder();
    }

    public static BitbucketPipelinesPipelineLinksBuilder builder(final BitbucketPipelinesPipelineLinks from) {
        return new BitbucketPipelinesPipelineLinksBuilder()
                .type(from.type())
                .self(from.self())
                .steps(from.steps())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelinesPipelineLinksBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelinesPipelineLinksBuilder self(final BitbucketPipelinesLinksSectionHref self) {
        this.self = self;
        return this;
    }

    public BitbucketPipelinesPipelineLinksBuilder steps(final BitbucketPipelinesLinksSectionHref steps) {
        this.steps = steps;
        return this;
    }

    public BitbucketPipelinesPipelineLinksBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelinesPipelineLinks build() {
        return new BitbucketPipelinesPipelineLinks(type, self, steps, additionalProperties);
    }
}
