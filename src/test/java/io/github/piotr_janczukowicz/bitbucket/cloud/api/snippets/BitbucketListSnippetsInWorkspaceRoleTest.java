package io.github.piotr_janczukowicz.bitbucket.cloud.api.snippets;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class BitbucketListSnippetsInWorkspaceRoleTest
        extends AbstractClosedStringEnumTest<BitbucketListSnippetsInWorkspaceRole> {

    BitbucketListSnippetsInWorkspaceRoleTest() {
        super(
                BitbucketListSnippetsInWorkspaceRole.class,
                BitbucketListSnippetsInWorkspaceRole::of,
                BitbucketListSnippetsInWorkspaceRole::value,
                "unknown-value");
    }
}
