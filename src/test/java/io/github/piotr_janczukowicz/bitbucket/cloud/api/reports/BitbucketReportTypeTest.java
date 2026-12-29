package io.github.piotr_janczukowicz.bitbucket.cloud.api.reports;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketReportTypeTest extends AbstractOpenStringEnumTest<BitbucketReportType> {

    BitbucketReportTypeTest() {
        super(
                BitbucketReportType.class,
                BitbucketReportType::of,
                BitbucketReportType::value,
                "unknown-value",
                BitbucketReportType.UNRECOGNIZED);
    }
}
