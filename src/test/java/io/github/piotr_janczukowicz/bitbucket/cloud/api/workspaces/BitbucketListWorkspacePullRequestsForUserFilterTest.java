package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketListWorkspacePullRequestsForUserFilterTest {

    @Test
    void constructor_shouldCopyState_whenSourceChanges() {
        final List<BitbucketListWorkspacePullRequestsForUserState> source =
                new ArrayList<>(List.of(BitbucketListWorkspacePullRequestsForUserState.OPEN));
        final BitbucketListWorkspacePullRequestsForUserFilter value =
                BitbucketListWorkspacePullRequestsForUserFilterBuilder.builder(
                                BitbucketListWorkspacePullRequestsForUserFilterBuilder.builder()
                                        .state(List.of(BitbucketListWorkspacePullRequestsForUserState.OPEN))
                                        .q("q")
                                        .sort("sort")
                                        .build())
                        .state(source)
                        .build();

        source.clear();

        assertThat(value.state()).isEqualTo(List.of(BitbucketListWorkspacePullRequestsForUserState.OPEN));
    }

    @Test
    void toQueryValues_shouldHoldEveryGivenParameterUnderItsWireName() {
        final BitbucketListWorkspacePullRequestsForUserFilter filter =
                BitbucketListWorkspacePullRequestsForUserFilterBuilder.builder()
                        .state(List.of(BitbucketListWorkspacePullRequestsForUserState.OPEN))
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
        final BitbucketListWorkspacePullRequestsForUserFilter filter =
                BitbucketListWorkspacePullRequestsForUserFilterBuilder.builder()
                        .state(List.of(BitbucketListWorkspacePullRequestsForUserState.OPEN))
                        .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsExactly(Map.entry("state", List.of("OPEN")));
    }

    @Test
    void toQueryValues_shouldBeEmpty_whenNoParameterIsSet() {
        final BitbucketListWorkspacePullRequestsForUserFilter filter =
                BitbucketListWorkspacePullRequestsForUserFilter.empty();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).isEmpty();
    }
}
