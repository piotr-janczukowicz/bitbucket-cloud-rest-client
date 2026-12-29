package io.github.piotr_janczukowicz.bitbucket.cloud.api.gpg;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPaginatedGpgUserKeysTest {

    @Test
    void constructor_shouldRefuse_whenSizeIsBelowTheMinimum() {
        final BitbucketPaginatedGpgUserKeysBuilder builder = BitbucketPaginatedGpgUserKeysBuilder.builder(
                        GpgCatalogFixtures.paginatedGpgUserKeys())
                .size(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSizeIsTheMinimum() {
        final BitbucketPaginatedGpgUserKeysBuilder builder = BitbucketPaginatedGpgUserKeysBuilder.builder(
                        GpgCatalogFixtures.paginatedGpgUserKeys())
                .size(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPageIsBelowTheMinimum() {
        final BitbucketPaginatedGpgUserKeysBuilder builder = BitbucketPaginatedGpgUserKeysBuilder.builder(
                        GpgCatalogFixtures.paginatedGpgUserKeys())
                .page(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPageIsTheMinimum() {
        final BitbucketPaginatedGpgUserKeysBuilder builder = BitbucketPaginatedGpgUserKeysBuilder.builder(
                        GpgCatalogFixtures.paginatedGpgUserKeys())
                .page(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPagelenIsBelowTheMinimum() {
        final BitbucketPaginatedGpgUserKeysBuilder builder = BitbucketPaginatedGpgUserKeysBuilder.builder(
                        GpgCatalogFixtures.paginatedGpgUserKeys())
                .pagelen(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPagelenIsTheMinimum() {
        final BitbucketPaginatedGpgUserKeysBuilder builder = BitbucketPaginatedGpgUserKeysBuilder.builder(
                        GpgCatalogFixtures.paginatedGpgUserKeys())
                .pagelen(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveValuesNull_whenValuesIsNull() {
        final BitbucketPaginatedGpgUserKeys value = BitbucketPaginatedGpgUserKeysBuilder.builder(
                        GpgCatalogFixtures.paginatedGpgUserKeys())
                .values(null)
                .build();

        assertThat(value.values()).isNull();
    }
}
