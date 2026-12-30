package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketParticipantRoleTest extends AbstractOpenStringEnumTest<BitbucketParticipantRole> {

    BitbucketParticipantRoleTest() {
        super(
                BitbucketParticipantRole.class,
                BitbucketParticipantRole::of,
                BitbucketParticipantRole::value,
                "unknown-value",
                BitbucketParticipantRole.UNRECOGNIZED);
    }
}
