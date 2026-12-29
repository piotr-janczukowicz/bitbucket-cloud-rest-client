package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketPullRequestStateCheckStatusTest
        extends AbstractOpenStringEnumTest<BitbucketPullRequestStateCheckStatus> {

    BitbucketPullRequestStateCheckStatusTest() {
        super(
                BitbucketPullRequestStateCheckStatus.class,
                BitbucketPullRequestStateCheckStatus::of,
                BitbucketPullRequestStateCheckStatus::value,
                "unknown-value",
                BitbucketPullRequestStateCheckStatus.UNRECOGNIZED);
    }
}
