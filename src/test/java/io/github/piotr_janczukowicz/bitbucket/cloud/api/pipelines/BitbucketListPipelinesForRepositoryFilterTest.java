package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketListPipelinesForRepositoryFilterTest {

    @Test
    void constructor_shouldRefuse_whenPageIsBelowTheMinimum() {
        final BitbucketListPipelinesForRepositoryFilterBuilder builder =
                BitbucketListPipelinesForRepositoryFilterBuilder.builder(
                                BitbucketListPipelinesForRepositoryFilterBuilder.builder()
                                        .creatorUuid("creator.uuid")
                                        .targetRefType(BitbucketListPipelinesForRepositoryTargetRefType.BRANCH)
                                        .targetRefName("target.ref_name")
                                        .targetBranch("target.branch")
                                        .targetCommitHash("target.commit.hash")
                                        .targetSelectorPattern("target.selector.pattern")
                                        .targetSelectorType(
                                                BitbucketListPipelinesForRepositoryTargetSelectorType.BRANCH)
                                        .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                                        .triggerType(BitbucketListPipelinesForRepositoryTriggerType.PUSH)
                                        .status(BitbucketListPipelinesForRepositoryStatus.PARSING)
                                        .sort(BitbucketListPipelinesForRepositorySort.CREATOR_UUID)
                                        .page(1)
                                        .build())
                        .page(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPageIsTheMinimum() {
        final BitbucketListPipelinesForRepositoryFilterBuilder builder =
                BitbucketListPipelinesForRepositoryFilterBuilder.builder(
                                BitbucketListPipelinesForRepositoryFilterBuilder.builder()
                                        .creatorUuid("creator.uuid")
                                        .targetRefType(BitbucketListPipelinesForRepositoryTargetRefType.BRANCH)
                                        .targetRefName("target.ref_name")
                                        .targetBranch("target.branch")
                                        .targetCommitHash("target.commit.hash")
                                        .targetSelectorPattern("target.selector.pattern")
                                        .targetSelectorType(
                                                BitbucketListPipelinesForRepositoryTargetSelectorType.BRANCH)
                                        .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                                        .triggerType(BitbucketListPipelinesForRepositoryTriggerType.PUSH)
                                        .status(BitbucketListPipelinesForRepositoryStatus.PARSING)
                                        .sort(BitbucketListPipelinesForRepositorySort.CREATOR_UUID)
                                        .page(1)
                                        .build())
                        .page(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final BitbucketListPipelinesForRepositoryFilter filter =
                BitbucketListPipelinesForRepositoryFilterBuilder.builder()
                        .creatorUuid("creator.uuid")
                        .targetRefType(BitbucketListPipelinesForRepositoryTargetRefType.BRANCH)
                        .targetRefName("target.ref_name")
                        .targetBranch("target.branch")
                        .targetCommitHash("target.commit.hash")
                        .targetSelectorPattern("target.selector.pattern")
                        .targetSelectorType(BitbucketListPipelinesForRepositoryTargetSelectorType.BRANCH)
                        .createdOn(Instant.parse("2026-01-01T00:00:00Z"))
                        .triggerType(BitbucketListPipelinesForRepositoryTriggerType.PUSH)
                        .status(BitbucketListPipelinesForRepositoryStatus.PARSING)
                        .sort(BitbucketListPipelinesForRepositorySort.CREATOR_UUID)
                        .page(1)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("creator.uuid", "creator.uuid"),
                        Map.entry("target.ref_type", "BRANCH"),
                        Map.entry("target.ref_name", "target.ref_name"),
                        Map.entry("target.branch", "target.branch"),
                        Map.entry("target.commit.hash", "target.commit.hash"),
                        Map.entry("target.selector.pattern", "target.selector.pattern"),
                        Map.entry("target.selector.type", "BRANCH"),
                        Map.entry("created_on", "2026-01-01T00:00:00Z"),
                        Map.entry("trigger_type", "PUSH"),
                        Map.entry("status", "PARSING"),
                        Map.entry("sort", "creator.uuid"),
                        Map.entry("page", "1"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final BitbucketListPipelinesForRepositoryFilter filter =
                BitbucketListPipelinesForRepositoryFilterBuilder.builder()
                        .creatorUuid("creator.uuid")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("creator.uuid", "creator.uuid"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final BitbucketListPipelinesForRepositoryFilter filter = BitbucketListPipelinesForRepositoryFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
