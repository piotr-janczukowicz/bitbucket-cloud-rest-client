package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketWorkspaceMembershipTest {

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketWorkspaceMembership value = BitbucketWorkspaceMembershipBuilder.builder(
                        WorkspacesCatalogFixtures.workspaceMembership())
                .additionalProperties(null)
                .build();

        assertThat(value.additionalProperties()).isEmpty();
    }
}
