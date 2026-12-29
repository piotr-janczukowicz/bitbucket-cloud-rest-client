package io.github.piotr_janczukowicz.bitbucket.cloud.api.commitstatuses;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketListCommitStatusesForCommitFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final BitbucketListCommitStatusesForCommitFilter filter =
                BitbucketListCommitStatusesForCommitFilterBuilder.builder()
                        .refname("refname")
                        .q("q")
                        .sort("sort")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(Map.entry("refname", "refname"), Map.entry("q", "q"), Map.entry("sort", "sort"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final BitbucketListCommitStatusesForCommitFilter filter =
                BitbucketListCommitStatusesForCommitFilterBuilder.builder()
                        .refname("refname")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("refname", "refname"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final BitbucketListCommitStatusesForCommitFilter filter = BitbucketListCommitStatusesForCommitFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
