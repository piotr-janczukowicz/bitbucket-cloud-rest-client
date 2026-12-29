package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketPipelineBuildNumberBuilder {

    private String type;
    private Integer next;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineBuildNumberBuilder() {}

    public static BitbucketPipelineBuildNumberBuilder builder() {
        return new BitbucketPipelineBuildNumberBuilder();
    }

    public static BitbucketPipelineBuildNumberBuilder builder(final BitbucketPipelineBuildNumber from) {
        return new BitbucketPipelineBuildNumberBuilder()
                .type(from.type())
                .next(from.next())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineBuildNumberBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineBuildNumberBuilder next(final Integer next) {
        this.next = next;
        return this;
    }

    public BitbucketPipelineBuildNumberBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineBuildNumber build() {
        return new BitbucketPipelineBuildNumber(type, next, additionalProperties);
    }
}
