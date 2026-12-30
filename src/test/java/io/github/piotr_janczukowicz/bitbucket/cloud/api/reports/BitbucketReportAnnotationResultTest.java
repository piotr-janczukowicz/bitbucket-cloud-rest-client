package io.github.piotr_janczukowicz.bitbucket.cloud.api.reports;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketReportAnnotationResultTest extends AbstractOpenStringEnumTest<BitbucketReportAnnotationResult> {

    BitbucketReportAnnotationResultTest() {
        super(
                BitbucketReportAnnotationResult.class,
                BitbucketReportAnnotationResult::of,
                BitbucketReportAnnotationResult::value,
                "unknown-value",
                BitbucketReportAnnotationResult.UNRECOGNIZED);
    }
}
