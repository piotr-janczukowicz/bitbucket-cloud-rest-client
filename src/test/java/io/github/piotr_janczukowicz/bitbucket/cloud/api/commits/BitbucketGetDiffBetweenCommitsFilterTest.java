package io.github.piotr_janczukowicz.bitbucket.cloud.api.commits;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketGetDiffBetweenCommitsFilterTest {

    @Test
    void constructor_shouldCopyPath_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final BitbucketGetDiffBetweenCommitsFilter value = BitbucketGetDiffBetweenCommitsFilterBuilder.builder(
                        BitbucketGetDiffBetweenCommitsFilterBuilder.builder()
                                .context(1)
                                .path(List.of("path"))
                                .ignoreWhitespace(true)
                                .binary(true)
                                .renames(true)
                                .merge(true)
                                .topic(true)
                                .build())
                .path(source)
                .build();

        source.clear();

        assertThat(value.path()).isEqualTo(List.of("item-0"));
    }

    @Test
    void toQueryValues_shouldHoldEveryGivenParameterUnderItsWireName() {
        final BitbucketGetDiffBetweenCommitsFilter filter = BitbucketGetDiffBetweenCommitsFilterBuilder.builder()
                .context(1)
                .path(List.of("path"))
                .ignoreWhitespace(true)
                .binary(true)
                .renames(true)
                .merge(true)
                .topic(true)
                .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query)
                .containsExactly(
                        Map.entry("context", List.of("1")),
                        Map.entry("path", List.of("path")),
                        Map.entry("ignore_whitespace", List.of("true")),
                        Map.entry("binary", List.of("true")),
                        Map.entry("renames", List.of("true")),
                        Map.entry("merge", List.of("true")),
                        Map.entry("topic", List.of("true")));
    }

    @Test
    void toQueryValues_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final BitbucketGetDiffBetweenCommitsFilter filter =
                BitbucketGetDiffBetweenCommitsFilterBuilder.builder().context(1).build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsExactly(Map.entry("context", List.of("1")));
    }

    @Test
    void toQueryValues_shouldBeEmpty_whenNoParameterIsSet() {
        final BitbucketGetDiffBetweenCommitsFilter filter = BitbucketGetDiffBetweenCommitsFilter.empty();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).isEmpty();
    }

    @Test
    void toQueryValues_shouldSendEachValue_whenPathHasTwo() {
        final BitbucketGetDiffBetweenCommitsFilter filter = BitbucketGetDiffBetweenCommitsFilterBuilder.builder(
                        BitbucketGetDiffBetweenCommitsFilter.empty())
                .path(List.of("a", "b"))
                .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsEntry("path", List.of("a", "b"));
    }
}
