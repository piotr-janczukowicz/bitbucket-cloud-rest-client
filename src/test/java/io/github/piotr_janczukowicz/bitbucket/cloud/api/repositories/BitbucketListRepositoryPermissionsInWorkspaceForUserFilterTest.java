package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketListRepositoryPermissionsInWorkspaceForUserFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final BitbucketListRepositoryPermissionsInWorkspaceForUserFilter filter =
                BitbucketListRepositoryPermissionsInWorkspaceForUserFilterBuilder.builder()
                        .q("q")
                        .sort("sort")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("q", "q"), Map.entry("sort", "sort"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final BitbucketListRepositoryPermissionsInWorkspaceForUserFilter filter =
                BitbucketListRepositoryPermissionsInWorkspaceForUserFilterBuilder.builder()
                        .q("q")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("q", "q"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final BitbucketListRepositoryPermissionsInWorkspaceForUserFilter filter =
                BitbucketListRepositoryPermissionsInWorkspaceForUserFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
