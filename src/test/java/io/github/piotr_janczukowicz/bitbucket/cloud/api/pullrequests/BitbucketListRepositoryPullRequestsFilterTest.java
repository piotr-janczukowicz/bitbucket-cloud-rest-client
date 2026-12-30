package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketListRepositoryPullRequestsFilterTest {

    @Test
    void constructor_shouldCopyState_whenSourceChanges() {
        final List<BitbucketListRepositoryPullRequestsState> source =
                new ArrayList<>(List.of(BitbucketListRepositoryPullRequestsState.OPEN));
        final BitbucketListRepositoryPullRequestsFilter value =
                BitbucketListRepositoryPullRequestsFilterBuilder.builder(
                                BitbucketListRepositoryPullRequestsFilterBuilder.builder()
                                        .state(List.of(BitbucketListRepositoryPullRequestsState.OPEN))
                                        .q("q")
                                        .sort("sort")
                                        .build())
                        .state(source)
                        .build();

        source.clear();

        assertThat(value.state()).isEqualTo(List.of(BitbucketListRepositoryPullRequestsState.OPEN));
    }

    @Test
    void toQueryValues_shouldHoldEveryGivenParameterUnderItsWireName() {
        final BitbucketListRepositoryPullRequestsFilter filter =
                BitbucketListRepositoryPullRequestsFilterBuilder.builder()
                        .state(List.of(BitbucketListRepositoryPullRequestsState.OPEN))
                        .q("q")
                        .sort("sort")
                        .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query)
                .containsExactly(
                        Map.entry("state", List.of("OPEN")),
                        Map.entry("q", List.of("q")),
                        Map.entry("sort", List.of("sort")));
    }

    @Test
    void toQueryValues_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final BitbucketListRepositoryPullRequestsFilter filter =
                BitbucketListRepositoryPullRequestsFilterBuilder.builder()
                        .state(List.of(BitbucketListRepositoryPullRequestsState.OPEN))
                        .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsExactly(Map.entry("state", List.of("OPEN")));
    }

    @Test
    void toQueryValues_shouldBeEmpty_whenNoParameterIsSet() {
        final BitbucketListRepositoryPullRequestsFilter filter = BitbucketListRepositoryPullRequestsFilter.empty();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).isEmpty();
    }
}
