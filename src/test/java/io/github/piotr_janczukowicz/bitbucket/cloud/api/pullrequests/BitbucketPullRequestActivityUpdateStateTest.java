package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketPullRequestActivityUpdateStateTest
        extends AbstractOpenStringEnumTest<BitbucketPullRequestActivityUpdateState> {

    BitbucketPullRequestActivityUpdateStateTest() {
        super(
                BitbucketPullRequestActivityUpdateState.class,
                BitbucketPullRequestActivityUpdateState::of,
                BitbucketPullRequestActivityUpdateState::value,
                "unknown-value",
                BitbucketPullRequestActivityUpdateState.UNRECOGNIZED);
    }
}
