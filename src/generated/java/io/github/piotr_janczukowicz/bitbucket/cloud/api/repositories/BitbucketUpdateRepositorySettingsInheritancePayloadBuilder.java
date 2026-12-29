package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketUpdateRepositorySettingsInheritancePayloadBuilder {

    private String type;
    private Map<String, Object> overrideSettings;
    private Map<String, Object> additionalProperties;

    private BitbucketUpdateRepositorySettingsInheritancePayloadBuilder() {}

    public static BitbucketUpdateRepositorySettingsInheritancePayloadBuilder builder() {
        return new BitbucketUpdateRepositorySettingsInheritancePayloadBuilder();
    }

    public static BitbucketUpdateRepositorySettingsInheritancePayloadBuilder builder(final BitbucketUpdateRepositorySettingsInheritancePayload from) {
        return new BitbucketUpdateRepositorySettingsInheritancePayloadBuilder()
                .type(from.type())
                .overrideSettings(from.overrideSettings())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketUpdateRepositorySettingsInheritancePayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketUpdateRepositorySettingsInheritancePayloadBuilder overrideSettings(final Map<String, Object> overrideSettings) {
        this.overrideSettings = overrideSettings;
        return this;
    }

    public BitbucketUpdateRepositorySettingsInheritancePayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketUpdateRepositorySettingsInheritancePayload build() {
        return new BitbucketUpdateRepositorySettingsInheritancePayload(type, overrideSettings, additionalProperties);
    }
}
