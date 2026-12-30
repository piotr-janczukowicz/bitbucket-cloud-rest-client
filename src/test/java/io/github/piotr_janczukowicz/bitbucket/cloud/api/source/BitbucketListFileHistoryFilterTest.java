package io.github.piotr_janczukowicz.bitbucket.cloud.api.source;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketListFileHistoryFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final BitbucketListFileHistoryFilter filter = BitbucketListFileHistoryFilterBuilder.builder()
                .renames("renames")
                .q("q")
                .sort("sort")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(Map.entry("renames", "renames"), Map.entry("q", "q"), Map.entry("sort", "sort"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final BitbucketListFileHistoryFilter filter = BitbucketListFileHistoryFilterBuilder.builder()
                .renames("renames")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("renames", "renames"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final BitbucketListFileHistoryFilter filter = BitbucketListFileHistoryFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
