package io.github.piotr_janczukowicz.bitbucket.cloud.api.mergequeues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketListMergeQueuePullRequestsFilterTest {

    @Test
    void constructor_shouldRefuse_whenPageIsBelowTheMinimum() {
        final BitbucketListMergeQueuePullRequestsFilterBuilder builder =
                BitbucketListMergeQueuePullRequestsFilterBuilder.builder(
                                BitbucketListMergeQueuePullRequestsFilterBuilder.builder()
                                        .page(1)
                                        .build())
                        .page(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPageIsTheMinimum() {
        final BitbucketListMergeQueuePullRequestsFilterBuilder builder =
                BitbucketListMergeQueuePullRequestsFilterBuilder.builder(
                                BitbucketListMergeQueuePullRequestsFilterBuilder.builder()
                                        .page(1)
                                        .build())
                        .page(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final BitbucketListMergeQueuePullRequestsFilter filter =
                BitbucketListMergeQueuePullRequestsFilterBuilder.builder()
                        .page(1)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("page", "1"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final BitbucketListMergeQueuePullRequestsFilter filter = BitbucketListMergeQueuePullRequestsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
