package io.github.piotr_janczukowicz.bitbucket.cloud.api.ssh;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPaginatedSshUserKeysTest {

    @Test
    void constructor_shouldRefuse_whenSizeIsBelowTheMinimum() {
        final BitbucketPaginatedSshUserKeysBuilder builder = BitbucketPaginatedSshUserKeysBuilder.builder(
                        SshCatalogFixtures.paginatedSshUserKeys())
                .size(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSizeIsTheMinimum() {
        final BitbucketPaginatedSshUserKeysBuilder builder = BitbucketPaginatedSshUserKeysBuilder.builder(
                        SshCatalogFixtures.paginatedSshUserKeys())
                .size(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPageIsBelowTheMinimum() {
        final BitbucketPaginatedSshUserKeysBuilder builder = BitbucketPaginatedSshUserKeysBuilder.builder(
                        SshCatalogFixtures.paginatedSshUserKeys())
                .page(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPageIsTheMinimum() {
        final BitbucketPaginatedSshUserKeysBuilder builder = BitbucketPaginatedSshUserKeysBuilder.builder(
                        SshCatalogFixtures.paginatedSshUserKeys())
                .page(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPagelenIsBelowTheMinimum() {
        final BitbucketPaginatedSshUserKeysBuilder builder = BitbucketPaginatedSshUserKeysBuilder.builder(
                        SshCatalogFixtures.paginatedSshUserKeys())
                .pagelen(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPagelenIsTheMinimum() {
        final BitbucketPaginatedSshUserKeysBuilder builder = BitbucketPaginatedSshUserKeysBuilder.builder(
                        SshCatalogFixtures.paginatedSshUserKeys())
                .pagelen(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveValuesNull_whenValuesIsNull() {
        final BitbucketPaginatedSshUserKeys value = BitbucketPaginatedSshUserKeysBuilder.builder(
                        SshCatalogFixtures.paginatedSshUserKeys())
                .values(null)
                .build();

        assertThat(value.values()).isNull();
    }
}
