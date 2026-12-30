package io.github.piotr_janczukowicz.bitbucket.cloud.api.reports;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketReportDataTypeTest extends AbstractOpenStringEnumTest<BitbucketReportDataType> {

    BitbucketReportDataTypeTest() {
        super(
                BitbucketReportDataType.class,
                BitbucketReportDataType::of,
                BitbucketReportDataType::value,
                "unknown-value",
                BitbucketReportDataType.UNRECOGNIZED);
    }
}
