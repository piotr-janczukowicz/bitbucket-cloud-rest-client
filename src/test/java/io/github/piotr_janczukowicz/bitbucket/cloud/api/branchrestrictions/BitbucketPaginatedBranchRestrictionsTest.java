package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchrestrictions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPaginatedBranchRestrictionsTest {

    @Test
    void constructor_shouldRefuse_whenSizeIsBelowTheMinimum() {
        final BitbucketPaginatedBranchRestrictionsBuilder builder = BitbucketPaginatedBranchRestrictionsBuilder.builder(
                        BranchRestrictionsCatalogFixtures.paginatedBranchRestrictions())
                .size(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSizeIsTheMinimum() {
        final BitbucketPaginatedBranchRestrictionsBuilder builder = BitbucketPaginatedBranchRestrictionsBuilder.builder(
                        BranchRestrictionsCatalogFixtures.paginatedBranchRestrictions())
                .size(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPageIsBelowTheMinimum() {
        final BitbucketPaginatedBranchRestrictionsBuilder builder = BitbucketPaginatedBranchRestrictionsBuilder.builder(
                        BranchRestrictionsCatalogFixtures.paginatedBranchRestrictions())
                .page(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPageIsTheMinimum() {
        final BitbucketPaginatedBranchRestrictionsBuilder builder = BitbucketPaginatedBranchRestrictionsBuilder.builder(
                        BranchRestrictionsCatalogFixtures.paginatedBranchRestrictions())
                .page(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPagelenIsBelowTheMinimum() {
        final BitbucketPaginatedBranchRestrictionsBuilder builder = BitbucketPaginatedBranchRestrictionsBuilder.builder(
                        BranchRestrictionsCatalogFixtures.paginatedBranchRestrictions())
                .pagelen(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPagelenIsTheMinimum() {
        final BitbucketPaginatedBranchRestrictionsBuilder builder = BitbucketPaginatedBranchRestrictionsBuilder.builder(
                        BranchRestrictionsCatalogFixtures.paginatedBranchRestrictions())
                .pagelen(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveValuesNull_whenValuesIsNull() {
        final BitbucketPaginatedBranchRestrictions value = BitbucketPaginatedBranchRestrictionsBuilder.builder(
                        BranchRestrictionsCatalogFixtures.paginatedBranchRestrictions())
                .values(null)
                .build();

        assertThat(value.values()).isNull();
    }
}
