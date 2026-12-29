package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchrestrictions;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketListBranchRestrictionsFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final BitbucketListBranchRestrictionsFilter filter = BitbucketListBranchRestrictionsFilterBuilder.builder()
                .kind("kind")
                .pattern("pattern")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("kind", "kind"), Map.entry("pattern", "pattern"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final BitbucketListBranchRestrictionsFilter filter = BitbucketListBranchRestrictionsFilterBuilder.builder()
                .kind("kind")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("kind", "kind"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final BitbucketListBranchRestrictionsFilter filter = BitbucketListBranchRestrictionsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
