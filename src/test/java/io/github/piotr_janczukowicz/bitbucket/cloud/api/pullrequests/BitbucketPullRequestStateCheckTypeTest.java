package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketPullRequestStateCheckTypeTest extends AbstractOpenStringEnumTest<BitbucketPullRequestStateCheckType> {

    BitbucketPullRequestStateCheckTypeTest() {
        super(
                BitbucketPullRequestStateCheckType.class,
                BitbucketPullRequestStateCheckType::of,
                BitbucketPullRequestStateCheckType::value,
                "unknown-value",
                BitbucketPullRequestStateCheckType.UNRECOGNIZED);
    }
}
