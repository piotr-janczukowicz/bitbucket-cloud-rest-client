package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketListRepositoriesInWorkspaceFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final BitbucketListRepositoriesInWorkspaceFilter filter =
                BitbucketListRepositoriesInWorkspaceFilterBuilder.builder()
                        .role(BitbucketListRepositoriesInWorkspaceRole.ADMIN)
                        .q("q")
                        .sort("sort")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("role", "admin"), Map.entry("q", "q"), Map.entry("sort", "sort"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final BitbucketListRepositoriesInWorkspaceFilter filter =
                BitbucketListRepositoriesInWorkspaceFilterBuilder.builder()
                        .role(BitbucketListRepositoriesInWorkspaceRole.ADMIN)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("role", "admin"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final BitbucketListRepositoriesInWorkspaceFilter filter = BitbucketListRepositoriesInWorkspaceFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
