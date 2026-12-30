package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketPullRequestStateTest extends AbstractOpenStringEnumTest<BitbucketPullRequestState> {

    BitbucketPullRequestStateTest() {
        super(
                BitbucketPullRequestState.class,
                BitbucketPullRequestState::of,
                BitbucketPullRequestState::value,
                "unknown-value",
                BitbucketPullRequestState.UNRECOGNIZED);
    }
}
