package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketPullRequestRenderedDescriptionMarkupTest
        extends AbstractOpenStringEnumTest<BitbucketPullRequestRenderedDescriptionMarkup> {

    BitbucketPullRequestRenderedDescriptionMarkupTest() {
        super(
                BitbucketPullRequestRenderedDescriptionMarkup.class,
                BitbucketPullRequestRenderedDescriptionMarkup::of,
                BitbucketPullRequestRenderedDescriptionMarkup::value,
                "unknown-value",
                BitbucketPullRequestRenderedDescriptionMarkup.UNRECOGNIZED);
    }
}
