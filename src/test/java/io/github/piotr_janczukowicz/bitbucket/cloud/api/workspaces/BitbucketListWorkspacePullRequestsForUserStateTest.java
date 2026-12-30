package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class BitbucketListWorkspacePullRequestsForUserStateTest
        extends AbstractClosedStringEnumTest<BitbucketListWorkspacePullRequestsForUserState> {

    BitbucketListWorkspacePullRequestsForUserStateTest() {
        super(
                BitbucketListWorkspacePullRequestsForUserState.class,
                BitbucketListWorkspacePullRequestsForUserState::of,
                BitbucketListWorkspacePullRequestsForUserState::value,
                "unknown-value");
    }
}
