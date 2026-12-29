package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketPullRequestRenderedTitleMarkupTest
        extends AbstractOpenStringEnumTest<BitbucketPullRequestRenderedTitleMarkup> {

    BitbucketPullRequestRenderedTitleMarkupTest() {
        super(
                BitbucketPullRequestRenderedTitleMarkup.class,
                BitbucketPullRequestRenderedTitleMarkup::of,
                BitbucketPullRequestRenderedTitleMarkup::value,
                "unknown-value",
                BitbucketPullRequestRenderedTitleMarkup.UNRECOGNIZED);
    }
}
