package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketCurrentUserPermissionCheckTest {

    @Test
    void constructor_shouldRefuseNull_whenTypeIsNull() {
        final BitbucketCurrentUserPermissionCheckBuilder builder = BitbucketCurrentUserPermissionCheckBuilder.builder(
                        PullRequestsCatalogFixtures.currentUserPermissionCheck())
                .type(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("type");
    }

    @Test
    void constructor_shouldRefuseNull_whenStatusIsNull() {
        final BitbucketCurrentUserPermissionCheckBuilder builder = BitbucketCurrentUserPermissionCheckBuilder.builder(
                        PullRequestsCatalogFixtures.currentUserPermissionCheck())
                .status(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("status");
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketCurrentUserPermissionCheck value = BitbucketCurrentUserPermissionCheckBuilder.builder(
                        PullRequestsCatalogFixtures.currentUserPermissionCheck())
                .additionalProperties(null)
                .build();

        assertThat(value.additionalProperties()).isEmpty();
    }
}
