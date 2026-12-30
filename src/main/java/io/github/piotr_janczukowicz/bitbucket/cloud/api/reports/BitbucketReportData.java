package io.github.piotr_janczukowicz.bitbucket.cloud.api.reports;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketReportData(
        @Nullable BitbucketReportDataType type,
        @Nullable String title,
        @Nullable BitbucketReportDataValue value) {}
