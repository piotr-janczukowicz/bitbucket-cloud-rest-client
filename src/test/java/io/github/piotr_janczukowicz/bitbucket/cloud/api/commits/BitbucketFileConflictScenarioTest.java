package io.github.piotr_janczukowicz.bitbucket.cloud.api.commits;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketFileConflictScenarioTest extends AbstractOpenStringEnumTest<BitbucketFileConflictScenario> {

    BitbucketFileConflictScenarioTest() {
        super(
                BitbucketFileConflictScenario.class,
                BitbucketFileConflictScenario::of,
                BitbucketFileConflictScenario::value,
                "unknown-value",
                BitbucketFileConflictScenario.UNRECOGNIZED);
    }
}
