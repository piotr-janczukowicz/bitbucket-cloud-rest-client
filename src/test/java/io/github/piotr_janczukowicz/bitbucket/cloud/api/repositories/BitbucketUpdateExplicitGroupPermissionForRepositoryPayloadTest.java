package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketUpdateExplicitGroupPermissionForRepositoryPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenPermissionIsNull() {
        final BitbucketUpdateExplicitGroupPermissionForRepositoryPayloadBuilder builder =
                BitbucketUpdateExplicitGroupPermissionForRepositoryPayloadBuilder.builder(
                                RepositoriesCatalogFixtures.updateExplicitGroupPermissionForRepositoryPayload())
                        .permission(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("permission");
    }
}
