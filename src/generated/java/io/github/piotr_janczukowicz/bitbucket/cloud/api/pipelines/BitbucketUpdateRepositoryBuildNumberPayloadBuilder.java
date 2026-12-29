package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketUpdateRepositoryBuildNumberPayloadBuilder {

    private String type;
    private Integer next;
    private Map<String, Object> additionalProperties;

    private BitbucketUpdateRepositoryBuildNumberPayloadBuilder() {}

    public static BitbucketUpdateRepositoryBuildNumberPayloadBuilder builder() {
        return new BitbucketUpdateRepositoryBuildNumberPayloadBuilder();
    }

    public static BitbucketUpdateRepositoryBuildNumberPayloadBuilder builder(final BitbucketUpdateRepositoryBuildNumberPayload from) {
        return new BitbucketUpdateRepositoryBuildNumberPayloadBuilder()
                .type(from.type())
                .next(from.next())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketUpdateRepositoryBuildNumberPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketUpdateRepositoryBuildNumberPayloadBuilder next(final Integer next) {
        this.next = next;
        return this;
    }

    public BitbucketUpdateRepositoryBuildNumberPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketUpdateRepositoryBuildNumberPayload build() {
        return new BitbucketUpdateRepositoryBuildNumberPayload(type, next, additionalProperties);
    }
}
