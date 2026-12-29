package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class BitbucketSearchCodeConfigSearchModeTest
        extends AbstractClosedStringEnumTest<BitbucketSearchCodeConfigSearchMode> {

    BitbucketSearchCodeConfigSearchModeTest() {
        super(
                BitbucketSearchCodeConfigSearchMode.class,
                BitbucketSearchCodeConfigSearchMode::of,
                BitbucketSearchCodeConfigSearchMode::value,
                "unknown-value");
    }
}
