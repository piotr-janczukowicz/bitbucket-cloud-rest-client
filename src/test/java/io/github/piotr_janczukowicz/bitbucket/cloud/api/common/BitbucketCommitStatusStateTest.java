package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketCommitStatusStateTest extends AbstractOpenStringEnumTest<BitbucketCommitStatusState> {

    BitbucketCommitStatusStateTest() {
        super(
                BitbucketCommitStatusState.class,
                BitbucketCommitStatusState::of,
                BitbucketCommitStatusState::value,
                "unknown-value",
                BitbucketCommitStatusState.UNRECOGNIZED);
    }
}
