package io.github.piotr_janczukowicz.bitbucket.cloud.api.addon;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketUpdateInstalledAppPayloadBuilder {

    private Map<String, Object> descriptor;
    private String descriptorUrl;

    private BitbucketUpdateInstalledAppPayloadBuilder() {}

    public static BitbucketUpdateInstalledAppPayloadBuilder builder() {
        return new BitbucketUpdateInstalledAppPayloadBuilder();
    }

    public static BitbucketUpdateInstalledAppPayloadBuilder builder(final BitbucketUpdateInstalledAppPayload from) {
        return new BitbucketUpdateInstalledAppPayloadBuilder()
                .descriptor(from.descriptor())
                .descriptorUrl(from.descriptorUrl());
    }

    public BitbucketUpdateInstalledAppPayloadBuilder descriptor(final Map<String, Object> descriptor) {
        this.descriptor = descriptor;
        return this;
    }

    public BitbucketUpdateInstalledAppPayloadBuilder descriptorUrl(final String descriptorUrl) {
        this.descriptorUrl = descriptorUrl;
        return this;
    }

    public BitbucketUpdateInstalledAppPayload build() {
        return new BitbucketUpdateInstalledAppPayload(descriptor, descriptorUrl);
    }
}
