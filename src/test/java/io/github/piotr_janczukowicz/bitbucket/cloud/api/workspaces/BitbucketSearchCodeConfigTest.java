package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketSearchCodeConfigTest {

    @Test
    void constructor_shouldRefuse_whenMaxResultsIsBelowTheMinimum() {
        final BitbucketSearchCodeConfigBuilder builder = BitbucketSearchCodeConfigBuilder.builder(
                        WorkspacesCatalogFixtures.searchCodeConfig())
                .maxResults(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMaxResultsIsTheMinimum() {
        final BitbucketSearchCodeConfigBuilder builder = BitbucketSearchCodeConfigBuilder.builder(
                        WorkspacesCatalogFixtures.searchCodeConfig())
                .maxResults(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenMaxResultsIsAboveTheMaximum() {
        final BitbucketSearchCodeConfigBuilder builder = BitbucketSearchCodeConfigBuilder.builder(
                        WorkspacesCatalogFixtures.searchCodeConfig())
                .maxResults(101);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMaxResultsIsTheMaximum() {
        final BitbucketSearchCodeConfigBuilder builder = BitbucketSearchCodeConfigBuilder.builder(
                        WorkspacesCatalogFixtures.searchCodeConfig())
                .maxResults(100);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
