package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPaginatedProjectDeployKeysTest {

    @Test
    void constructor_shouldRefuse_whenSizeIsBelowTheMinimum() {
        final BitbucketPaginatedProjectDeployKeysBuilder builder = BitbucketPaginatedProjectDeployKeysBuilder.builder(
                        DeploymentsCatalogFixtures.paginatedProjectDeployKeys())
                .size(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSizeIsTheMinimum() {
        final BitbucketPaginatedProjectDeployKeysBuilder builder = BitbucketPaginatedProjectDeployKeysBuilder.builder(
                        DeploymentsCatalogFixtures.paginatedProjectDeployKeys())
                .size(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPageIsBelowTheMinimum() {
        final BitbucketPaginatedProjectDeployKeysBuilder builder = BitbucketPaginatedProjectDeployKeysBuilder.builder(
                        DeploymentsCatalogFixtures.paginatedProjectDeployKeys())
                .page(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPageIsTheMinimum() {
        final BitbucketPaginatedProjectDeployKeysBuilder builder = BitbucketPaginatedProjectDeployKeysBuilder.builder(
                        DeploymentsCatalogFixtures.paginatedProjectDeployKeys())
                .page(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPagelenIsBelowTheMinimum() {
        final BitbucketPaginatedProjectDeployKeysBuilder builder = BitbucketPaginatedProjectDeployKeysBuilder.builder(
                        DeploymentsCatalogFixtures.paginatedProjectDeployKeys())
                .pagelen(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPagelenIsTheMinimum() {
        final BitbucketPaginatedProjectDeployKeysBuilder builder = BitbucketPaginatedProjectDeployKeysBuilder.builder(
                        DeploymentsCatalogFixtures.paginatedProjectDeployKeys())
                .pagelen(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveValuesNull_whenValuesIsNull() {
        final BitbucketPaginatedProjectDeployKeys value = BitbucketPaginatedProjectDeployKeysBuilder.builder(
                        DeploymentsCatalogFixtures.paginatedProjectDeployKeys())
                .values(null)
                .build();

        assertThat(value.values()).isNull();
    }
}
