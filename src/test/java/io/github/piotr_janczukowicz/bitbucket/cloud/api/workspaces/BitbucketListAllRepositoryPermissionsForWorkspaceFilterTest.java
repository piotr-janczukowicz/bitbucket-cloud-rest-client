package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketListAllRepositoryPermissionsForWorkspaceFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final BitbucketListAllRepositoryPermissionsForWorkspaceFilter filter =
                BitbucketListAllRepositoryPermissionsForWorkspaceFilterBuilder.builder()
                        .q("q")
                        .sort("sort")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("q", "q"), Map.entry("sort", "sort"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final BitbucketListAllRepositoryPermissionsForWorkspaceFilter filter =
                BitbucketListAllRepositoryPermissionsForWorkspaceFilterBuilder.builder()
                        .q("q")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("q", "q"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final BitbucketListAllRepositoryPermissionsForWorkspaceFilter filter =
                BitbucketListAllRepositoryPermissionsForWorkspaceFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
