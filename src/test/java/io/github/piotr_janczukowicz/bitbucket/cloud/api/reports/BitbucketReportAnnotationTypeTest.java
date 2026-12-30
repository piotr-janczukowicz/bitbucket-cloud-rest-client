package io.github.piotr_janczukowicz.bitbucket.cloud.api.reports;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketReportAnnotationTypeTest extends AbstractOpenStringEnumTest<BitbucketReportAnnotationType> {

    BitbucketReportAnnotationTypeTest() {
        super(
                BitbucketReportAnnotationType.class,
                BitbucketReportAnnotationType::of,
                BitbucketReportAnnotationType::value,
                "unknown-value",
                BitbucketReportAnnotationType.UNRECOGNIZED);
    }
}
