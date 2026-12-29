package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketPullRequestStateCheckStateTest extends AbstractOpenStringEnumTest<BitbucketPullRequestStateCheckState> {

    BitbucketPullRequestStateCheckStateTest() {
        super(
                BitbucketPullRequestStateCheckState.class,
                BitbucketPullRequestStateCheckState::of,
                BitbucketPullRequestStateCheckState::value,
                "unknown-value",
                BitbucketPullRequestStateCheckState.UNRECOGNIZED);
    }
}
