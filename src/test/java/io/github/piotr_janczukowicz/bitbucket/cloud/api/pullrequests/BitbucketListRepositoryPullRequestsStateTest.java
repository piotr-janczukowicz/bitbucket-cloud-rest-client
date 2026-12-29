package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class BitbucketListRepositoryPullRequestsStateTest
        extends AbstractClosedStringEnumTest<BitbucketListRepositoryPullRequestsState> {

    BitbucketListRepositoryPullRequestsStateTest() {
        super(
                BitbucketListRepositoryPullRequestsState.class,
                BitbucketListRepositoryPullRequestsState::of,
                BitbucketListRepositoryPullRequestsState::value,
                "unknown-value");
    }
}
