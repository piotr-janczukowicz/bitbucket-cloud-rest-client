package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketGitMergeabilityCheckReasonTest extends AbstractOpenStringEnumTest<BitbucketGitMergeabilityCheckReason> {

    BitbucketGitMergeabilityCheckReasonTest() {
        super(
                BitbucketGitMergeabilityCheckReason.class,
                BitbucketGitMergeabilityCheckReason::of,
                BitbucketGitMergeabilityCheckReason::value,
                "unknown-value",
                BitbucketGitMergeabilityCheckReason.UNRECOGNIZED);
    }
}
