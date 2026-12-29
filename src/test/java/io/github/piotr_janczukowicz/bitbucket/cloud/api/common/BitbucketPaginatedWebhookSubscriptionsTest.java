package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPaginatedWebhookSubscriptionsTest {

    @Test
    void constructor_shouldLeaveValuesNull_whenValuesIsNull() {
        final BitbucketPaginatedWebhookSubscriptions value = BitbucketPaginatedWebhookSubscriptionsBuilder.builder(
                        CommonCatalogFixtures.paginatedWebhookSubscriptions())
                .values(null)
                .build();

        assertThat(value.values()).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPagelenIsBelowTheMinimum() {
        final BitbucketPaginatedWebhookSubscriptionsBuilder builder =
                BitbucketPaginatedWebhookSubscriptionsBuilder.builder(
                                CommonCatalogFixtures.paginatedWebhookSubscriptions())
                        .pagelen(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPagelenIsTheMinimum() {
        final BitbucketPaginatedWebhookSubscriptionsBuilder builder =
                BitbucketPaginatedWebhookSubscriptionsBuilder.builder(
                                CommonCatalogFixtures.paginatedWebhookSubscriptions())
                        .pagelen(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPagelenIsAboveTheMaximum() {
        final BitbucketPaginatedWebhookSubscriptionsBuilder builder =
                BitbucketPaginatedWebhookSubscriptionsBuilder.builder(
                                CommonCatalogFixtures.paginatedWebhookSubscriptions())
                        .pagelen(101);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPagelenIsTheMaximum() {
        final BitbucketPaginatedWebhookSubscriptionsBuilder builder =
                BitbucketPaginatedWebhookSubscriptionsBuilder.builder(
                                CommonCatalogFixtures.paginatedWebhookSubscriptions())
                        .pagelen(100);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
