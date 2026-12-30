package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketRepositoryUserPermissionTest {

    @Test
    void constructor_shouldRefuseNull_whenTypeIsNull() {
        final BitbucketRepositoryUserPermissionBuilder builder = BitbucketRepositoryUserPermissionBuilder.builder(
                        RepositoriesCatalogFixtures.repositoryUserPermission())
                .type(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("type");
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketRepositoryUserPermission value = BitbucketRepositoryUserPermissionBuilder.builder(
                        RepositoriesCatalogFixtures.repositoryUserPermission())
                .additionalProperties(null)
                .build();

        assertThat(value.additionalProperties()).isEmpty();
    }
}
