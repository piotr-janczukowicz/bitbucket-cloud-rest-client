package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketGitMergeabilityCheckStatusTest extends AbstractOpenStringEnumTest<BitbucketGitMergeabilityCheckStatus> {

    BitbucketGitMergeabilityCheckStatusTest() {
        super(
                BitbucketGitMergeabilityCheckStatus.class,
                BitbucketGitMergeabilityCheckStatus::of,
                BitbucketGitMergeabilityCheckStatus::value,
                "unknown-value",
                BitbucketGitMergeabilityCheckStatus.UNRECOGNIZED);
    }
}
