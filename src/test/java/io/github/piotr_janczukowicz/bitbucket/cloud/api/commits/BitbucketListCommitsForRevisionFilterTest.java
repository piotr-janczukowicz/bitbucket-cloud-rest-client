package io.github.piotr_janczukowicz.bitbucket.cloud.api.commits;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketListCommitsForRevisionFilterTest {

    @Test
    void constructor_shouldCopyInclude_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final BitbucketListCommitsForRevisionFilter value = BitbucketListCommitsForRevisionFilterBuilder.builder(
                        BitbucketListCommitsForRevisionFilterBuilder.builder()
                                .include(List.of("include"))
                                .exclude(List.of("exclude"))
                                .path("path")
                                .build())
                .include(source)
                .build();

        source.clear();

        assertThat(value.include()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyExclude_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final BitbucketListCommitsForRevisionFilter value = BitbucketListCommitsForRevisionFilterBuilder.builder(
                        BitbucketListCommitsForRevisionFilterBuilder.builder()
                                .include(List.of("include"))
                                .exclude(List.of("exclude"))
                                .path("path")
                                .build())
                .exclude(source)
                .build();

        source.clear();

        assertThat(value.exclude()).isEqualTo(List.of("item-0"));
    }

    @Test
    void toQueryValues_shouldHoldEveryGivenParameterUnderItsWireName() {
        final BitbucketListCommitsForRevisionFilter filter = BitbucketListCommitsForRevisionFilterBuilder.builder()
                .include(List.of("include"))
                .exclude(List.of("exclude"))
                .path("path")
                .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query)
                .containsExactly(
                        Map.entry("include", List.of("include")),
                        Map.entry("exclude", List.of("exclude")),
                        Map.entry("path", List.of("path")));
    }

    @Test
    void toQueryValues_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final BitbucketListCommitsForRevisionFilter filter = BitbucketListCommitsForRevisionFilterBuilder.builder()
                .include(List.of("include"))
                .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsExactly(Map.entry("include", List.of("include")));
    }

    @Test
    void toQueryValues_shouldBeEmpty_whenNoParameterIsSet() {
        final BitbucketListCommitsForRevisionFilter filter = BitbucketListCommitsForRevisionFilter.empty();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).isEmpty();
    }

    @Test
    void toQueryValues_shouldSendEachValue_whenIncludeHasTwo() {
        final BitbucketListCommitsForRevisionFilter filter = BitbucketListCommitsForRevisionFilterBuilder.builder(
                        BitbucketListCommitsForRevisionFilter.empty())
                .include(List.of("a", "b"))
                .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsEntry("include", List.of("a", "b"));
    }

    @Test
    void toQueryValues_shouldSendEachValue_whenExcludeHasTwo() {
        final BitbucketListCommitsForRevisionFilter filter = BitbucketListCommitsForRevisionFilterBuilder.builder(
                        BitbucketListCommitsForRevisionFilter.empty())
                .exclude(List.of("a", "b"))
                .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsEntry("exclude", List.of("a", "b"));
    }
}
