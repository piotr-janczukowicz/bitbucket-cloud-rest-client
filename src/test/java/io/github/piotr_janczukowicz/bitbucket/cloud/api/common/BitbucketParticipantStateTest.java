package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketParticipantStateTest extends AbstractOpenStringEnumTest<BitbucketParticipantState> {

    BitbucketParticipantStateTest() {
        super(
                BitbucketParticipantState.class,
                BitbucketParticipantState::of,
                BitbucketParticipantState::value,
                "unknown-value",
                BitbucketParticipantState.UNRECOGNIZED);
    }
}
