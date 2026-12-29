package io.github.piotr_janczukowicz.bitbucket.cloud.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketFileConflictBuilder {

    private String type;
    private String path;
    private BitbucketFileConflictScenario scenario;
    private String message;
    private Map<String, Object> additionalProperties;

    private BitbucketFileConflictBuilder() {}

    public static BitbucketFileConflictBuilder builder() {
        return new BitbucketFileConflictBuilder();
    }

    public static BitbucketFileConflictBuilder builder(final BitbucketFileConflict from) {
        return new BitbucketFileConflictBuilder()
                .type(from.type())
                .path(from.path())
                .scenario(from.scenario())
                .message(from.message())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketFileConflictBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketFileConflictBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public BitbucketFileConflictBuilder scenario(final BitbucketFileConflictScenario scenario) {
        this.scenario = scenario;
        return this;
    }

    public BitbucketFileConflictBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public BitbucketFileConflictBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketFileConflict build() {
        return new BitbucketFileConflict(type, path, scenario, message, additionalProperties);
    }
}
