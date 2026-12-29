package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketRepositoryPermissionTest {

    @Test
    void constructor_shouldRefuseNull_whenTypeIsNull() {
        final BitbucketRepositoryPermissionBuilder builder = BitbucketRepositoryPermissionBuilder.builder(
                        CommonCatalogFixtures.repositoryPermission())
                .type(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("type");
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketRepositoryPermission value = BitbucketRepositoryPermissionBuilder.builder(
                        CommonCatalogFixtures.repositoryPermission())
                .additionalProperties(null)
                .build();

        assertThat(value.additionalProperties()).isEmpty();
    }
}
