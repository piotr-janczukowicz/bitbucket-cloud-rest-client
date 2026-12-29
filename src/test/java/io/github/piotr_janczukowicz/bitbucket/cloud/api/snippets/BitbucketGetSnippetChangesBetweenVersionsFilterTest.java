package io.github.piotr_janczukowicz.bitbucket.cloud.api.snippets;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketGetSnippetChangesBetweenVersionsFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final BitbucketGetSnippetChangesBetweenVersionsFilter filter =
                BitbucketGetSnippetChangesBetweenVersionsFilterBuilder.builder()
                        .path("path")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("path", "path"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final BitbucketGetSnippetChangesBetweenVersionsFilter filter =
                BitbucketGetSnippetChangesBetweenVersionsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
