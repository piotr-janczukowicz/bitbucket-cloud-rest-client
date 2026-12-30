package io.github.piotr_janczukowicz.bitbucket.cloud.api.refs;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPaginatedBranchesTest {

    @Test
    void constructor_shouldRefuse_whenSizeIsBelowTheMinimum() {
        final BitbucketPaginatedBranchesBuilder builder = BitbucketPaginatedBranchesBuilder.builder(
                        RefsCatalogFixtures.paginatedBranches())
                .size(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSizeIsTheMinimum() {
        final BitbucketPaginatedBranchesBuilder builder = BitbucketPaginatedBranchesBuilder.builder(
                        RefsCatalogFixtures.paginatedBranches())
                .size(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPageIsBelowTheMinimum() {
        final BitbucketPaginatedBranchesBuilder builder = BitbucketPaginatedBranchesBuilder.builder(
                        RefsCatalogFixtures.paginatedBranches())
                .page(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPageIsTheMinimum() {
        final BitbucketPaginatedBranchesBuilder builder = BitbucketPaginatedBranchesBuilder.builder(
                        RefsCatalogFixtures.paginatedBranches())
                .page(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPagelenIsBelowTheMinimum() {
        final BitbucketPaginatedBranchesBuilder builder = BitbucketPaginatedBranchesBuilder.builder(
                        RefsCatalogFixtures.paginatedBranches())
                .pagelen(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPagelenIsTheMinimum() {
        final BitbucketPaginatedBranchesBuilder builder = BitbucketPaginatedBranchesBuilder.builder(
                        RefsCatalogFixtures.paginatedBranches())
                .pagelen(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveValuesNull_whenValuesIsNull() {
        final BitbucketPaginatedBranches value = BitbucketPaginatedBranchesBuilder.builder(
                        RefsCatalogFixtures.paginatedBranches())
                .values(null)
                .build();

        assertThat(value.values()).isNull();
    }
}
