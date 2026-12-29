package io.github.piotr_janczukowicz.bitbucket.cloud.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketUpdateExplicitGroupPermissionForProjectPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenPermissionIsNull() {
        final BitbucketUpdateExplicitGroupPermissionForProjectPayloadBuilder builder =
                BitbucketUpdateExplicitGroupPermissionForProjectPayloadBuilder.builder(
                                ProjectsCatalogFixtures.updateExplicitGroupPermissionForProjectPayload())
                        .permission(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("permission");
    }
}
