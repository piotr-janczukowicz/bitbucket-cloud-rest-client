package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketPullRequestCommentTaskContentMarkupTest
        extends AbstractOpenStringEnumTest<BitbucketPullRequestCommentTaskContentMarkup> {

    BitbucketPullRequestCommentTaskContentMarkupTest() {
        super(
                BitbucketPullRequestCommentTaskContentMarkup.class,
                BitbucketPullRequestCommentTaskContentMarkup::of,
                BitbucketPullRequestCommentTaskContentMarkup::value,
                "unknown-value",
                BitbucketPullRequestCommentTaskContentMarkup.UNRECOGNIZED);
    }
}
