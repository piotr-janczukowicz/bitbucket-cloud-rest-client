package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketPullRequestSummaryMarkupTest extends AbstractOpenStringEnumTest<BitbucketPullRequestSummaryMarkup> {

    BitbucketPullRequestSummaryMarkupTest() {
        super(
                BitbucketPullRequestSummaryMarkup.class,
                BitbucketPullRequestSummaryMarkup::of,
                BitbucketPullRequestSummaryMarkup::value,
                "unknown-value",
                BitbucketPullRequestSummaryMarkup.UNRECOGNIZED);
    }
}
