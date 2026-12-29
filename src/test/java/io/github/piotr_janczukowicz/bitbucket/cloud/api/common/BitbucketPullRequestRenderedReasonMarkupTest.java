package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketPullRequestRenderedReasonMarkupTest
        extends AbstractOpenStringEnumTest<BitbucketPullRequestRenderedReasonMarkup> {

    BitbucketPullRequestRenderedReasonMarkupTest() {
        super(
                BitbucketPullRequestRenderedReasonMarkup.class,
                BitbucketPullRequestRenderedReasonMarkup::of,
                BitbucketPullRequestRenderedReasonMarkup::value,
                "unknown-value",
                BitbucketPullRequestRenderedReasonMarkup.UNRECOGNIZED);
    }
}
