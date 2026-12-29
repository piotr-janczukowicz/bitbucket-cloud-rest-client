package io.github.piotr_janczukowicz.bitbucket.cloud.api.refs;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class RefsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCreateBranchPayloadIsCopied() {
        final BitbucketCreateBranchPayload fixture = RefsCatalogFixtures.createBranchPayload();

        assertThat(BitbucketCreateBranchPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateBranchTargetIsCopied() {
        final BitbucketCreateBranchTarget fixture = RefsCatalogFixtures.createBranchTarget();

        assertThat(BitbucketCreateBranchTargetBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateTagPayloadIsCopied() {
        final BitbucketCreateTagPayload fixture = RefsCatalogFixtures.createTagPayload();

        assertThat(BitbucketCreateTagPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListBranchesFilterIsCopied() {
        final BitbucketListBranchesFilter fixture = RefsCatalogFixtures.listBranchesFilter();

        assertThat(BitbucketListBranchesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListRefsFilterIsCopied() {
        final BitbucketListRefsFilter fixture = RefsCatalogFixtures.listRefsFilter();

        assertThat(BitbucketListRefsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListTagsFilterIsCopied() {
        final BitbucketListTagsFilter fixture = RefsCatalogFixtures.listTagsFilter();

        assertThat(BitbucketListTagsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedBranchesIsCopied() {
        final BitbucketPaginatedBranches fixture = RefsCatalogFixtures.paginatedBranches();

        assertThat(BitbucketPaginatedBranchesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedRefsIsCopied() {
        final BitbucketPaginatedRefs fixture = RefsCatalogFixtures.paginatedRefs();

        assertThat(BitbucketPaginatedRefsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedTagsIsCopied() {
        final BitbucketPaginatedTags fixture = RefsCatalogFixtures.paginatedTags();

        assertThat(BitbucketPaginatedTagsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
