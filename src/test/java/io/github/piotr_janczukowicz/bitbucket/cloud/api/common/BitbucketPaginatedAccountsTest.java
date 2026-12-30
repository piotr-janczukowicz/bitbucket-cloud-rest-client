package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPaginatedAccountsTest {

    @Test
    void constructor_shouldRefuse_whenSizeIsBelowTheMinimum() {
        final BitbucketPaginatedAccountsBuilder builder = BitbucketPaginatedAccountsBuilder.builder(
                        CommonCatalogFixtures.paginatedAccounts())
                .size(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSizeIsTheMinimum() {
        final BitbucketPaginatedAccountsBuilder builder = BitbucketPaginatedAccountsBuilder.builder(
                        CommonCatalogFixtures.paginatedAccounts())
                .size(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPageIsBelowTheMinimum() {
        final BitbucketPaginatedAccountsBuilder builder = BitbucketPaginatedAccountsBuilder.builder(
                        CommonCatalogFixtures.paginatedAccounts())
                .page(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPageIsTheMinimum() {
        final BitbucketPaginatedAccountsBuilder builder = BitbucketPaginatedAccountsBuilder.builder(
                        CommonCatalogFixtures.paginatedAccounts())
                .page(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPagelenIsBelowTheMinimum() {
        final BitbucketPaginatedAccountsBuilder builder = BitbucketPaginatedAccountsBuilder.builder(
                        CommonCatalogFixtures.paginatedAccounts())
                .pagelen(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPagelenIsTheMinimum() {
        final BitbucketPaginatedAccountsBuilder builder = BitbucketPaginatedAccountsBuilder.builder(
                        CommonCatalogFixtures.paginatedAccounts())
                .pagelen(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveValuesNull_whenValuesIsNull() {
        final BitbucketPaginatedAccounts value = BitbucketPaginatedAccountsBuilder.builder(
                        CommonCatalogFixtures.paginatedAccounts())
                .values(null)
                .build();

        assertThat(value.values()).isNull();
    }
}
