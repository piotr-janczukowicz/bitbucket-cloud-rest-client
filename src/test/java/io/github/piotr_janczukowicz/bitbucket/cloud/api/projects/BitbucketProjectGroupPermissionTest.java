package io.github.piotr_janczukowicz.bitbucket.cloud.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketProjectGroupPermissionTest {

    @Test
    void constructor_shouldRefuseNull_whenTypeIsNull() {
        final BitbucketProjectGroupPermissionBuilder builder = BitbucketProjectGroupPermissionBuilder.builder(
                        ProjectsCatalogFixtures.projectGroupPermission())
                .type(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("type");
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketProjectGroupPermission value = BitbucketProjectGroupPermissionBuilder.builder(
                        ProjectsCatalogFixtures.projectGroupPermission())
                .additionalProperties(null)
                .build();

        assertThat(value.additionalProperties()).isEmpty();
    }
}
