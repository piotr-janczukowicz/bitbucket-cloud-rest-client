package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketWebhookSubscriptionBuilder {

    private String type;
    private String uuid;
    private String url;
    private String description;
    private BitbucketWebhookSubscriptionSubjectType subjectType;
    private BitbucketWebhookSubscriptionSubject subject;
    private Boolean active;
    private Instant createdAt;
    private List<BitbucketWebhookSubscriptionEvent> events;
    private Boolean secretSet;
    private String secret;
    private BitbucketWebhooksSubscriptionLinks links;
    private Boolean skipCertVerification;
    private Map<String, Object> additionalProperties;

    private BitbucketWebhookSubscriptionBuilder() {}

    public static BitbucketWebhookSubscriptionBuilder builder() {
        return new BitbucketWebhookSubscriptionBuilder();
    }

    public static BitbucketWebhookSubscriptionBuilder builder(final BitbucketWebhookSubscription from) {
        return new BitbucketWebhookSubscriptionBuilder()
                .type(from.type())
                .uuid(from.uuid())
                .url(from.url())
                .description(from.description())
                .subjectType(from.subjectType())
                .subject(from.subject())
                .active(from.active())
                .createdAt(from.createdAt())
                .events(from.events())
                .secretSet(from.secretSet())
                .secret(from.secret())
                .links(from.links())
                .skipCertVerification(from.skipCertVerification())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketWebhookSubscriptionBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketWebhookSubscriptionBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketWebhookSubscriptionBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public BitbucketWebhookSubscriptionBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public BitbucketWebhookSubscriptionBuilder subjectType(final BitbucketWebhookSubscriptionSubjectType subjectType) {
        this.subjectType = subjectType;
        return this;
    }

    public BitbucketWebhookSubscriptionBuilder subject(final BitbucketWebhookSubscriptionSubject subject) {
        this.subject = subject;
        return this;
    }

    public BitbucketWebhookSubscriptionBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public BitbucketWebhookSubscriptionBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public BitbucketWebhookSubscriptionBuilder events(final List<BitbucketWebhookSubscriptionEvent> events) {
        this.events = events;
        return this;
    }

    public BitbucketWebhookSubscriptionBuilder secretSet(final Boolean secretSet) {
        this.secretSet = secretSet;
        return this;
    }

    public BitbucketWebhookSubscriptionBuilder secret(final String secret) {
        this.secret = secret;
        return this;
    }

    public BitbucketWebhookSubscriptionBuilder links(final BitbucketWebhooksSubscriptionLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketWebhookSubscriptionBuilder skipCertVerification(final Boolean skipCertVerification) {
        this.skipCertVerification = skipCertVerification;
        return this;
    }

    public BitbucketWebhookSubscriptionBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketWebhookSubscription build() {
        return new BitbucketWebhookSubscription(type, uuid, url, description, subjectType, subject, active, createdAt, events, secretSet, secret, links, skipCertVerification, additionalProperties);
    }
}
