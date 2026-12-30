package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class BitbucketUpdatePullRequestTaskStateTest
        extends AbstractClosedStringEnumTest<BitbucketUpdatePullRequestTaskState> {

    BitbucketUpdatePullRequestTaskStateTest() {
        super(
                BitbucketUpdatePullRequestTaskState.class,
                BitbucketUpdatePullRequestTaskState::of,
                BitbucketUpdatePullRequestTaskState::value,
                "unknown-value");
    }
}
