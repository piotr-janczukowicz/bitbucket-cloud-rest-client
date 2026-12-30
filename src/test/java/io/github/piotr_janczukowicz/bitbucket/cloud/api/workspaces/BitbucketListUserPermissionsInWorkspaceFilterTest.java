package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketListUserPermissionsInWorkspaceFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final BitbucketListUserPermissionsInWorkspaceFilter filter =
                BitbucketListUserPermissionsInWorkspaceFilterBuilder.builder()
                        .q("q")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("q", "q"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final BitbucketListUserPermissionsInWorkspaceFilter filter =
                BitbucketListUserPermissionsInWorkspaceFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
