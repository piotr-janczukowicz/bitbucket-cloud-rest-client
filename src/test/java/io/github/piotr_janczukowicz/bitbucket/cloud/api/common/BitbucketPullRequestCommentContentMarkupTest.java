package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketPullRequestCommentContentMarkupTest
        extends AbstractOpenStringEnumTest<BitbucketPullRequestCommentContentMarkup> {

    BitbucketPullRequestCommentContentMarkupTest() {
        super(
                BitbucketPullRequestCommentContentMarkup.class,
                BitbucketPullRequestCommentContentMarkup::of,
                BitbucketPullRequestCommentContentMarkup::value,
                "unknown-value",
                BitbucketPullRequestCommentContentMarkup.UNRECOGNIZED);
    }
}
