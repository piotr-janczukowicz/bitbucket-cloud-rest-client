package io.github.piotr_janczukowicz.bitbucket.cloud.api.reports;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketReportDataBuilder {

    private BitbucketReportDataType type;
    private String title;
    private Map<String, Object> value;

    private BitbucketReportDataBuilder() {}

    public static BitbucketReportDataBuilder builder() {
        return new BitbucketReportDataBuilder();
    }

    public static BitbucketReportDataBuilder builder(final BitbucketReportData from) {
        return new BitbucketReportDataBuilder()
                .type(from.type())
                .title(from.title())
                .value(from.value());
    }

    public BitbucketReportDataBuilder type(final BitbucketReportDataType type) {
        this.type = type;
        return this;
    }

    public BitbucketReportDataBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public BitbucketReportDataBuilder value(final Map<String, Object> value) {
        this.value = value;
        return this;
    }

    public BitbucketReportData build() {
        return new BitbucketReportData(type, title, value);
    }
}
