package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketWebhookSubscriptionEvent;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketWebhookSubscriptionSubject;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketWebhookSubscriptionSubjectType;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketWebhooksSubscriptionLinks;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketUpdateWorkspaceHookPayloadBuilder {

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

    private BitbucketUpdateWorkspaceHookPayloadBuilder() {}

    public static BitbucketUpdateWorkspaceHookPayloadBuilder builder() {
        return new BitbucketUpdateWorkspaceHookPayloadBuilder();
    }

    public static BitbucketUpdateWorkspaceHookPayloadBuilder builder(final BitbucketUpdateWorkspaceHookPayload from) {
        return new BitbucketUpdateWorkspaceHookPayloadBuilder()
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

    public BitbucketUpdateWorkspaceHookPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketUpdateWorkspaceHookPayloadBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketUpdateWorkspaceHookPayloadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public BitbucketUpdateWorkspaceHookPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public BitbucketUpdateWorkspaceHookPayloadBuilder subjectType(final BitbucketWebhookSubscriptionSubjectType subjectType) {
        this.subjectType = subjectType;
        return this;
    }

    public BitbucketUpdateWorkspaceHookPayloadBuilder subject(final BitbucketWebhookSubscriptionSubject subject) {
        this.subject = subject;
        return this;
    }

    public BitbucketUpdateWorkspaceHookPayloadBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public BitbucketUpdateWorkspaceHookPayloadBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public BitbucketUpdateWorkspaceHookPayloadBuilder events(final List<BitbucketWebhookSubscriptionEvent> events) {
        this.events = events;
        return this;
    }

    public BitbucketUpdateWorkspaceHookPayloadBuilder secretSet(final Boolean secretSet) {
        this.secretSet = secretSet;
        return this;
    }

    public BitbucketUpdateWorkspaceHookPayloadBuilder secret(final String secret) {
        this.secret = secret;
        return this;
    }

    public BitbucketUpdateWorkspaceHookPayloadBuilder links(final BitbucketWebhooksSubscriptionLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketUpdateWorkspaceHookPayloadBuilder skipCertVerification(final Boolean skipCertVerification) {
        this.skipCertVerification = skipCertVerification;
        return this;
    }

    public BitbucketUpdateWorkspaceHookPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketUpdateWorkspaceHookPayload build() {
        return new BitbucketUpdateWorkspaceHookPayload(type, uuid, url, description, subjectType, subject, active, createdAt, events, secretSet, secret, links, skipCertVerification, additionalProperties);
    }
}
