package io.github.piotr_janczukowicz.bitbucket.cloud.api.reports;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketReportAnnotationSeverityTest extends AbstractOpenStringEnumTest<BitbucketReportAnnotationSeverity> {

    BitbucketReportAnnotationSeverityTest() {
        super(
                BitbucketReportAnnotationSeverity.class,
                BitbucketReportAnnotationSeverity::of,
                BitbucketReportAnnotationSeverity::value,
                "unknown-value",
                BitbucketReportAnnotationSeverity.UNRECOGNIZED);
    }
}
