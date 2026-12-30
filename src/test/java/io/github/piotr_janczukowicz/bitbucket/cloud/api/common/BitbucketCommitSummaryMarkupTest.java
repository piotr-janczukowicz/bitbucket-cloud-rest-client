package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketCommitSummaryMarkupTest extends AbstractOpenStringEnumTest<BitbucketCommitSummaryMarkup> {

    BitbucketCommitSummaryMarkupTest() {
        super(
                BitbucketCommitSummaryMarkup.class,
                BitbucketCommitSummaryMarkup::of,
                BitbucketCommitSummaryMarkup::value,
                "unknown-value",
                BitbucketCommitSummaryMarkup.UNRECOGNIZED);
    }
}
