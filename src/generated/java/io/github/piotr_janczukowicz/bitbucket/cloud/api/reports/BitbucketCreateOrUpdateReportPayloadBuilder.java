package io.github.piotr_janczukowicz.bitbucket.cloud.api.reports;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketCreateOrUpdateReportPayloadBuilder {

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

    private BitbucketCreateOrUpdateReportPayloadBuilder() {}

    public static BitbucketCreateOrUpdateReportPayloadBuilder builder() {
        return new BitbucketCreateOrUpdateReportPayloadBuilder();
    }

    public static BitbucketCreateOrUpdateReportPayloadBuilder builder(final BitbucketCreateOrUpdateReportPayload from) {
        return new BitbucketCreateOrUpdateReportPayloadBuilder()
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

    public BitbucketCreateOrUpdateReportPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCreateOrUpdateReportPayloadBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketCreateOrUpdateReportPayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public BitbucketCreateOrUpdateReportPayloadBuilder details(final String details) {
        this.details = details;
        return this;
    }

    public BitbucketCreateOrUpdateReportPayloadBuilder externalId(final String externalId) {
        this.externalId = externalId;
        return this;
    }

    public BitbucketCreateOrUpdateReportPayloadBuilder reporter(final String reporter) {
        this.reporter = reporter;
        return this;
    }

    public BitbucketCreateOrUpdateReportPayloadBuilder link(final String link) {
        this.link = link;
        return this;
    }

    public BitbucketCreateOrUpdateReportPayloadBuilder remoteLinkEnabled(final Boolean remoteLinkEnabled) {
        this.remoteLinkEnabled = remoteLinkEnabled;
        return this;
    }

    public BitbucketCreateOrUpdateReportPayloadBuilder logoUrl(final String logoUrl) {
        this.logoUrl = logoUrl;
        return this;
    }

    public BitbucketCreateOrUpdateReportPayloadBuilder reportType(final BitbucketReportType reportType) {
        this.reportType = reportType;
        return this;
    }

    public BitbucketCreateOrUpdateReportPayloadBuilder result(final BitbucketReportResult result) {
        this.result = result;
        return this;
    }

    public BitbucketCreateOrUpdateReportPayloadBuilder data(final List<BitbucketReportData> data) {
        this.data = data;
        return this;
    }

    public BitbucketCreateOrUpdateReportPayloadBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketCreateOrUpdateReportPayloadBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketCreateOrUpdateReportPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCreateOrUpdateReportPayload build() {
        return new BitbucketCreateOrUpdateReportPayload(type, uuid, title, details, externalId, reporter, link, remoteLinkEnabled, logoUrl, reportType, result, data, createdOn, updatedOn, additionalProperties);
    }
}
