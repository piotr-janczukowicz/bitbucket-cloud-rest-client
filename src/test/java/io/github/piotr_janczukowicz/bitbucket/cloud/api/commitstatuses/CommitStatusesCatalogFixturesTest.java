package io.github.piotr_janczukowicz.bitbucket.cloud.api.commitstatuses;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CommitStatusesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCreateBuildStatusForCommitPayloadIsCopied() {
        final BitbucketCreateBuildStatusForCommitPayload fixture =
                CommitStatusesCatalogFixtures.createBuildStatusForCommitPayload();

        assertThat(BitbucketCreateBuildStatusForCommitPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListCommitStatusesForCommitFilterIsCopied() {
        final BitbucketListCommitStatusesForCommitFilter fixture =
                CommitStatusesCatalogFixtures.listCommitStatusesForCommitFilter();

        assertThat(BitbucketListCommitStatusesForCommitFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateBuildStatusForCommitPayloadIsCopied() {
        final BitbucketUpdateBuildStatusForCommitPayload fixture =
                CommitStatusesCatalogFixtures.updateBuildStatusForCommitPayload();

        assertThat(BitbucketUpdateBuildStatusForCommitPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
