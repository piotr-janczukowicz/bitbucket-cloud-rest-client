package io.github.piotr_janczukowicz.bitbucket.cloud.api.webhooks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPaginatedHookEventsTest {

    @Test
    void constructor_shouldRefuse_whenSizeIsBelowTheMinimum() {
        final BitbucketPaginatedHookEventsBuilder builder = BitbucketPaginatedHookEventsBuilder.builder(
                        WebhooksCatalogFixtures.paginatedHookEvents())
                .size(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSizeIsTheMinimum() {
        final BitbucketPaginatedHookEventsBuilder builder = BitbucketPaginatedHookEventsBuilder.builder(
                        WebhooksCatalogFixtures.paginatedHookEvents())
                .size(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPageIsBelowTheMinimum() {
        final BitbucketPaginatedHookEventsBuilder builder = BitbucketPaginatedHookEventsBuilder.builder(
                        WebhooksCatalogFixtures.paginatedHookEvents())
                .page(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPageIsTheMinimum() {
        final BitbucketPaginatedHookEventsBuilder builder = BitbucketPaginatedHookEventsBuilder.builder(
                        WebhooksCatalogFixtures.paginatedHookEvents())
                .page(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPagelenIsBelowTheMinimum() {
        final BitbucketPaginatedHookEventsBuilder builder = BitbucketPaginatedHookEventsBuilder.builder(
                        WebhooksCatalogFixtures.paginatedHookEvents())
                .pagelen(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPagelenIsTheMinimum() {
        final BitbucketPaginatedHookEventsBuilder builder = BitbucketPaginatedHookEventsBuilder.builder(
                        WebhooksCatalogFixtures.paginatedHookEvents())
                .pagelen(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveValuesNull_whenValuesIsNull() {
        final BitbucketPaginatedHookEvents value = BitbucketPaginatedHookEventsBuilder.builder(
                        WebhooksCatalogFixtures.paginatedHookEvents())
                .values(null)
                .build();

        assertThat(value.values()).isNull();
    }
}
