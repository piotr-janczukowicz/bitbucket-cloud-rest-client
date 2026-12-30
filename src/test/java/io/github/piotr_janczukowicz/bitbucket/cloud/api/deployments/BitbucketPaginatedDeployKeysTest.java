package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPaginatedDeployKeysTest {

    @Test
    void constructor_shouldRefuse_whenSizeIsBelowTheMinimum() {
        final BitbucketPaginatedDeployKeysBuilder builder = BitbucketPaginatedDeployKeysBuilder.builder(
                        DeploymentsCatalogFixtures.paginatedDeployKeys())
                .size(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSizeIsTheMinimum() {
        final BitbucketPaginatedDeployKeysBuilder builder = BitbucketPaginatedDeployKeysBuilder.builder(
                        DeploymentsCatalogFixtures.paginatedDeployKeys())
                .size(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPageIsBelowTheMinimum() {
        final BitbucketPaginatedDeployKeysBuilder builder = BitbucketPaginatedDeployKeysBuilder.builder(
                        DeploymentsCatalogFixtures.paginatedDeployKeys())
                .page(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPageIsTheMinimum() {
        final BitbucketPaginatedDeployKeysBuilder builder = BitbucketPaginatedDeployKeysBuilder.builder(
                        DeploymentsCatalogFixtures.paginatedDeployKeys())
                .page(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPagelenIsBelowTheMinimum() {
        final BitbucketPaginatedDeployKeysBuilder builder = BitbucketPaginatedDeployKeysBuilder.builder(
                        DeploymentsCatalogFixtures.paginatedDeployKeys())
                .pagelen(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPagelenIsTheMinimum() {
        final BitbucketPaginatedDeployKeysBuilder builder = BitbucketPaginatedDeployKeysBuilder.builder(
                        DeploymentsCatalogFixtures.paginatedDeployKeys())
                .pagelen(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveValuesNull_whenValuesIsNull() {
        final BitbucketPaginatedDeployKeys value = BitbucketPaginatedDeployKeysBuilder.builder(
                        DeploymentsCatalogFixtures.paginatedDeployKeys())
                .values(null)
                .build();

        assertThat(value.values()).isNull();
    }
}
