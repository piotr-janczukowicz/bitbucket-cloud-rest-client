package io.github.piotr_janczukowicz.bitbucket.cloud.api.mergequeues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketListMergeQueuesFilterTest {

    @Test
    void constructor_shouldRefuse_whenPageIsBelowTheMinimum() {
        final BitbucketListMergeQueuesFilterBuilder builder = BitbucketListMergeQueuesFilterBuilder.builder(
                        BitbucketListMergeQueuesFilterBuilder.builder()
                                .targetBranch("target_branch")
                                .page(1)
                                .build())
                .page(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPageIsTheMinimum() {
        final BitbucketListMergeQueuesFilterBuilder builder = BitbucketListMergeQueuesFilterBuilder.builder(
                        BitbucketListMergeQueuesFilterBuilder.builder()
                                .targetBranch("target_branch")
                                .page(1)
                                .build())
                .page(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final BitbucketListMergeQueuesFilter filter = BitbucketListMergeQueuesFilterBuilder.builder()
                .targetBranch("target_branch")
                .page(1)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("target_branch", "target_branch"), Map.entry("page", "1"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final BitbucketListMergeQueuesFilter filter = BitbucketListMergeQueuesFilterBuilder.builder()
                .targetBranch("target_branch")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("target_branch", "target_branch"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final BitbucketListMergeQueuesFilter filter = BitbucketListMergeQueuesFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
