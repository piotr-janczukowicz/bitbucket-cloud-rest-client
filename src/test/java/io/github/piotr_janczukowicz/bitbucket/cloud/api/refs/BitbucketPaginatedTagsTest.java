package io.github.piotr_janczukowicz.bitbucket.cloud.api.refs;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPaginatedTagsTest {

    @Test
    void constructor_shouldRefuse_whenSizeIsBelowTheMinimum() {
        final BitbucketPaginatedTagsBuilder builder = BitbucketPaginatedTagsBuilder.builder(
                        RefsCatalogFixtures.paginatedTags())
                .size(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSizeIsTheMinimum() {
        final BitbucketPaginatedTagsBuilder builder = BitbucketPaginatedTagsBuilder.builder(
                        RefsCatalogFixtures.paginatedTags())
                .size(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPageIsBelowTheMinimum() {
        final BitbucketPaginatedTagsBuilder builder = BitbucketPaginatedTagsBuilder.builder(
                        RefsCatalogFixtures.paginatedTags())
                .page(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPageIsTheMinimum() {
        final BitbucketPaginatedTagsBuilder builder = BitbucketPaginatedTagsBuilder.builder(
                        RefsCatalogFixtures.paginatedTags())
                .page(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPagelenIsBelowTheMinimum() {
        final BitbucketPaginatedTagsBuilder builder = BitbucketPaginatedTagsBuilder.builder(
                        RefsCatalogFixtures.paginatedTags())
                .pagelen(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPagelenIsTheMinimum() {
        final BitbucketPaginatedTagsBuilder builder = BitbucketPaginatedTagsBuilder.builder(
                        RefsCatalogFixtures.paginatedTags())
                .pagelen(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveValuesNull_whenValuesIsNull() {
        final BitbucketPaginatedTags value = BitbucketPaginatedTagsBuilder.builder(RefsCatalogFixtures.paginatedTags())
                .values(null)
                .build();

        assertThat(value.values()).isNull();
    }
}
