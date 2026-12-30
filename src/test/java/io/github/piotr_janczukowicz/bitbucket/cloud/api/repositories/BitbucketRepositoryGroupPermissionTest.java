package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketRepositoryGroupPermissionTest {

    @Test
    void constructor_shouldRefuseNull_whenTypeIsNull() {
        final BitbucketRepositoryGroupPermissionBuilder builder = BitbucketRepositoryGroupPermissionBuilder.builder(
                        RepositoriesCatalogFixtures.repositoryGroupPermission())
                .type(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("type");
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketRepositoryGroupPermission value = BitbucketRepositoryGroupPermissionBuilder.builder(
                        RepositoriesCatalogFixtures.repositoryGroupPermission())
                .additionalProperties(null)
                .build();

        assertThat(value.additionalProperties()).isEmpty();
    }
}
