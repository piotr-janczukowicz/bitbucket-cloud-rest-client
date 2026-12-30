package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketUpdateExplicitUserPermissionForRepositoryPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenPermissionIsNull() {
        final BitbucketUpdateExplicitUserPermissionForRepositoryPayloadBuilder builder =
                BitbucketUpdateExplicitUserPermissionForRepositoryPayloadBuilder.builder(
                                RepositoriesCatalogFixtures.updateExplicitUserPermissionForRepositoryPayload())
                        .permission(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("permission");
    }
}
