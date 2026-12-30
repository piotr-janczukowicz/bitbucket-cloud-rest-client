package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketGetMergeTaskStatusForPullRequestResponseTaskStatusTest
        extends AbstractOpenStringEnumTest<BitbucketGetMergeTaskStatusForPullRequestResponseTaskStatus> {

    BitbucketGetMergeTaskStatusForPullRequestResponseTaskStatusTest() {
        super(
                BitbucketGetMergeTaskStatusForPullRequestResponseTaskStatus.class,
                BitbucketGetMergeTaskStatusForPullRequestResponseTaskStatus::of,
                BitbucketGetMergeTaskStatusForPullRequestResponseTaskStatus::value,
                "unknown-value",
                BitbucketGetMergeTaskStatusForPullRequestResponseTaskStatus.UNRECOGNIZED);
    }
}
