package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketWorkspaceForkingModeTest extends AbstractOpenStringEnumTest<BitbucketWorkspaceForkingMode> {

    BitbucketWorkspaceForkingModeTest() {
        super(
                BitbucketWorkspaceForkingMode.class,
                BitbucketWorkspaceForkingMode::of,
                BitbucketWorkspaceForkingMode::value,
                "unknown-value",
                BitbucketWorkspaceForkingMode.UNRECOGNIZED);
    }
}
