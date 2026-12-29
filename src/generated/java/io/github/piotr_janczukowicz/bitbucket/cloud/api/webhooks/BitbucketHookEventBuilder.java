package io.github.piotr_janczukowicz.bitbucket.cloud.api.webhooks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketHookEventBuilder {

    private BitbucketHookEventEvent event;
    private String category;
    private String label;
    private String description;

    private BitbucketHookEventBuilder() {}

    public static BitbucketHookEventBuilder builder() {
        return new BitbucketHookEventBuilder();
    }

    public static BitbucketHookEventBuilder builder(final BitbucketHookEvent from) {
        return new BitbucketHookEventBuilder()
                .event(from.event())
                .category(from.category())
                .label(from.label())
                .description(from.description());
    }

    public BitbucketHookEventBuilder event(final BitbucketHookEventEvent event) {
        this.event = event;
        return this;
    }

    public BitbucketHookEventBuilder category(final String category) {
        this.category = category;
        return this;
    }

    public BitbucketHookEventBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public BitbucketHookEventBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public BitbucketHookEvent build() {
        return new BitbucketHookEvent(event, category, label, description);
    }
}
