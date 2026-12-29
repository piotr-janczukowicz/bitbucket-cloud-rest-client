package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketCreatePipelineForRepositoryFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final BitbucketCreatePipelineForRepositoryFilter filter =
                BitbucketCreatePipelineForRepositoryFilterBuilder.builder()
                        .mergeDefaults(true)
                        .targetBranchToCreate("target_branch_to_create")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("merge_defaults", "true"),
                        Map.entry("target_branch_to_create", "target_branch_to_create"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final BitbucketCreatePipelineForRepositoryFilter filter =
                BitbucketCreatePipelineForRepositoryFilterBuilder.builder()
                        .mergeDefaults(true)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("merge_defaults", "true"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final BitbucketCreatePipelineForRepositoryFilter filter = BitbucketCreatePipelineForRepositoryFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
