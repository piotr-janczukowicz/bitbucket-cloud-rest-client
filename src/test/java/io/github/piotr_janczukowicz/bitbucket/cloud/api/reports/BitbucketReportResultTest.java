package io.github.piotr_janczukowicz.bitbucket.cloud.api.reports;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketReportResultTest extends AbstractOpenStringEnumTest<BitbucketReportResult> {

    BitbucketReportResultTest() {
        super(
                BitbucketReportResult.class,
                BitbucketReportResult::of,
                BitbucketReportResult::value,
                "unknown-value",
                BitbucketReportResult.UNRECOGNIZED);
    }
}
