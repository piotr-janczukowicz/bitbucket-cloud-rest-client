package io.github.piotr_janczukowicz.bitbucket.cloud.api.reports;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketCreateOrUpdateAnnotationPayloadBuilder {

    private String type;
    private String externalId;
    private String uuid;
    private BitbucketReportAnnotationType annotationType;
    private String path;
    private Integer line;
    private String summary;
    private String details;
    private BitbucketReportAnnotationResult result;
    private BitbucketReportAnnotationSeverity severity;
    private String link;
    private Instant createdOn;
    private Instant updatedOn;
    private Map<String, Object> additionalProperties;

    private BitbucketCreateOrUpdateAnnotationPayloadBuilder() {}

    public static BitbucketCreateOrUpdateAnnotationPayloadBuilder builder() {
        return new BitbucketCreateOrUpdateAnnotationPayloadBuilder();
    }

    public static BitbucketCreateOrUpdateAnnotationPayloadBuilder builder(final BitbucketCreateOrUpdateAnnotationPayload from) {
        return new BitbucketCreateOrUpdateAnnotationPayloadBuilder()
                .type(from.type())
                .externalId(from.externalId())
                .uuid(from.uuid())
                .annotationType(from.annotationType())
                .path(from.path())
                .line(from.line())
                .summary(from.summary())
                .details(from.details())
                .result(from.result())
                .severity(from.severity())
                .link(from.link())
                .createdOn(from.createdOn())
                .updatedOn(from.updatedOn())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCreateOrUpdateAnnotationPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCreateOrUpdateAnnotationPayloadBuilder externalId(final String externalId) {
        this.externalId = externalId;
        return this;
    }

    public BitbucketCreateOrUpdateAnnotationPayloadBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketCreateOrUpdateAnnotationPayloadBuilder annotationType(final BitbucketReportAnnotationType annotationType) {
        this.annotationType = annotationType;
        return this;
    }

    public BitbucketCreateOrUpdateAnnotationPayloadBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public BitbucketCreateOrUpdateAnnotationPayloadBuilder line(final Integer line) {
        this.line = line;
        return this;
    }

    public BitbucketCreateOrUpdateAnnotationPayloadBuilder summary(final String summary) {
        this.summary = summary;
        return this;
    }

    public BitbucketCreateOrUpdateAnnotationPayloadBuilder details(final String details) {
        this.details = details;
        return this;
    }

    public BitbucketCreateOrUpdateAnnotationPayloadBuilder result(final BitbucketReportAnnotationResult result) {
        this.result = result;
        return this;
    }

    public BitbucketCreateOrUpdateAnnotationPayloadBuilder severity(final BitbucketReportAnnotationSeverity severity) {
        this.severity = severity;
        return this;
    }

    public BitbucketCreateOrUpdateAnnotationPayloadBuilder link(final String link) {
        this.link = link;
        return this;
    }

    public BitbucketCreateOrUpdateAnnotationPayloadBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketCreateOrUpdateAnnotationPayloadBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketCreateOrUpdateAnnotationPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCreateOrUpdateAnnotationPayload build() {
        return new BitbucketCreateOrUpdateAnnotationPayload(type, externalId, uuid, annotationType, path, line, summary, details, result, severity, link, createdOn, updatedOn, additionalProperties);
    }
}
