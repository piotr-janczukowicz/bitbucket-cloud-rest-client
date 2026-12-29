package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketRepositoryInheritanceStateBuilder {

    private String type;
    private Map<String, Object> overrideSettings;
    private Map<String, Object> additionalProperties;

    private BitbucketRepositoryInheritanceStateBuilder() {}

    public static BitbucketRepositoryInheritanceStateBuilder builder() {
        return new BitbucketRepositoryInheritanceStateBuilder();
    }

    public static BitbucketRepositoryInheritanceStateBuilder builder(final BitbucketRepositoryInheritanceState from) {
        return new BitbucketRepositoryInheritanceStateBuilder()
                .type(from.type())
                .overrideSettings(from.overrideSettings())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketRepositoryInheritanceStateBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketRepositoryInheritanceStateBuilder overrideSettings(final Map<String, Object> overrideSettings) {
        this.overrideSettings = overrideSettings;
        return this;
    }

    public BitbucketRepositoryInheritanceStateBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketRepositoryInheritanceState build() {
        return new BitbucketRepositoryInheritanceState(type, overrideSettings, additionalProperties);
    }
}
