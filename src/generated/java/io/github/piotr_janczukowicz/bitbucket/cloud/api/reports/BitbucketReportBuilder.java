package io.github.piotr_janczukowicz.bitbucket.cloud.api.reports;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketReportBuilder {

    private String type;
    private String uuid;
    private String title;
    private String details;
    private String externalId;
    private String reporter;
    private String link;
    private Boolean remoteLinkEnabled;
    private String logoUrl;
    private BitbucketReportType reportType;
    private BitbucketReportResult result;
    private List<BitbucketReportData> data;
    private Instant createdOn;
    private Instant updatedOn;
    private Map<String, Object> additionalProperties;

    private BitbucketReportBuilder() {}

    public static BitbucketReportBuilder builder() {
        return new BitbucketReportBuilder();
    }

    public static BitbucketReportBuilder builder(final BitbucketReport from) {
        return new BitbucketReportBuilder()
                .type(from.type())
                .uuid(from.uuid())
                .title(from.title())
                .details(from.details())
                .externalId(from.externalId())
                .reporter(from.reporter())
                .link(from.link())
                .remoteLinkEnabled(from.remoteLinkEnabled())
                .logoUrl(from.logoUrl())
                .reportType(from.reportType())
                .result(from.result())
                .data(from.data())
                .createdOn(from.createdOn())
                .updatedOn(from.updatedOn())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketReportBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketReportBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketReportBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public BitbucketReportBuilder details(final String details) {
        this.details = details;
        return this;
    }

    public BitbucketReportBuilder externalId(final String externalId) {
        this.externalId = externalId;
        return this;
    }

    public BitbucketReportBuilder reporter(final String reporter) {
        this.reporter = reporter;
        return this;
    }

    public BitbucketReportBuilder link(final String link) {
        this.link = link;
        return this;
    }

    public BitbucketReportBuilder remoteLinkEnabled(final Boolean remoteLinkEnabled) {
        this.remoteLinkEnabled = remoteLinkEnabled;
        return this;
    }

    public BitbucketReportBuilder logoUrl(final String logoUrl) {
        this.logoUrl = logoUrl;
        return this;
    }

    public BitbucketReportBuilder reportType(final BitbucketReportType reportType) {
        this.reportType = reportType;
        return this;
    }

    public BitbucketReportBuilder result(final BitbucketReportResult result) {
        this.result = result;
        return this;
    }

    public BitbucketReportBuilder data(final List<BitbucketReportData> data) {
        this.data = data;
        return this;
    }

    public BitbucketReportBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketReportBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketReportBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketReport build() {
        return new BitbucketReport(type, uuid, title, details, externalId, reporter, link, remoteLinkEnabled, logoUrl, reportType, result, data, createdOn, updatedOn, additionalProperties);
    }
}
