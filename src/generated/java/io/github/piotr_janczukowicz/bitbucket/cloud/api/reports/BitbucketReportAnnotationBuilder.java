package io.github.piotr_janczukowicz.bitbucket.cloud.api.reports;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketReportAnnotationBuilder {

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

    private BitbucketReportAnnotationBuilder() {}

    public static BitbucketReportAnnotationBuilder builder() {
        return new BitbucketReportAnnotationBuilder();
    }

    public static BitbucketReportAnnotationBuilder builder(final BitbucketReportAnnotation from) {
        return new BitbucketReportAnnotationBuilder()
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

    public BitbucketReportAnnotationBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketReportAnnotationBuilder externalId(final String externalId) {
        this.externalId = externalId;
        return this;
    }

    public BitbucketReportAnnotationBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketReportAnnotationBuilder annotationType(final BitbucketReportAnnotationType annotationType) {
        this.annotationType = annotationType;
        return this;
    }

    public BitbucketReportAnnotationBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public BitbucketReportAnnotationBuilder line(final Integer line) {
        this.line = line;
        return this;
    }

    public BitbucketReportAnnotationBuilder summary(final String summary) {
        this.summary = summary;
        return this;
    }

    public BitbucketReportAnnotationBuilder details(final String details) {
        this.details = details;
        return this;
    }

    public BitbucketReportAnnotationBuilder result(final BitbucketReportAnnotationResult result) {
        this.result = result;
        return this;
    }

    public BitbucketReportAnnotationBuilder severity(final BitbucketReportAnnotationSeverity severity) {
        this.severity = severity;
        return this;
    }

    public BitbucketReportAnnotationBuilder link(final String link) {
        this.link = link;
        return this;
    }

    public BitbucketReportAnnotationBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketReportAnnotationBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketReportAnnotationBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketReportAnnotation build() {
        return new BitbucketReportAnnotation(type, externalId, uuid, annotationType, path, line, summary, details, result, severity, link, createdOn, updatedOn, additionalProperties);
    }
}
