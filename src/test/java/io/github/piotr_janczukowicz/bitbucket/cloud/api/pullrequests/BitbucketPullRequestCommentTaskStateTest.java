package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketPullRequestCommentTaskStateTest
        extends AbstractOpenStringEnumTest<BitbucketPullRequestCommentTaskState> {

    BitbucketPullRequestCommentTaskStateTest() {
        super(
                BitbucketPullRequestCommentTaskState.class,
                BitbucketPullRequestCommentTaskState::of,
                BitbucketPullRequestCommentTaskState::value,
                "unknown-value",
                BitbucketPullRequestCommentTaskState.UNRECOGNIZED);
    }
}
