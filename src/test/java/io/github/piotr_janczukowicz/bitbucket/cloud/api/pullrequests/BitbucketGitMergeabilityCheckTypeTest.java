package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketGitMergeabilityCheckTypeTest extends AbstractOpenStringEnumTest<BitbucketGitMergeabilityCheckType> {

    BitbucketGitMergeabilityCheckTypeTest() {
        super(
                BitbucketGitMergeabilityCheckType.class,
                BitbucketGitMergeabilityCheckType::of,
                BitbucketGitMergeabilityCheckType::value,
                "unknown-value",
                BitbucketGitMergeabilityCheckType.UNRECOGNIZED);
    }
}
