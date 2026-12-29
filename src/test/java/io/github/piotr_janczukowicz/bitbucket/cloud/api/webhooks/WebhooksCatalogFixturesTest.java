package io.github.piotr_janczukowicz.bitbucket.cloud.api.webhooks;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class WebhooksCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenHookEventIsCopied() {
        final BitbucketHookEvent fixture = WebhooksCatalogFixtures.hookEvent();

        assertThat(BitbucketHookEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedHookEventsIsCopied() {
        final BitbucketPaginatedHookEvents fixture = WebhooksCatalogFixtures.paginatedHookEvents();

        assertThat(BitbucketPaginatedHookEventsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSubjectTypesIsCopied() {
        final BitbucketSubjectTypes fixture = WebhooksCatalogFixtures.subjectTypes();

        assertThat(BitbucketSubjectTypesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSubjectTypesRepositoryIsCopied() {
        final BitbucketSubjectTypesRepository fixture = WebhooksCatalogFixtures.subjectTypesRepository();

        assertThat(BitbucketSubjectTypesRepositoryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSubjectTypesRepositoryLinksIsCopied() {
        final BitbucketSubjectTypesRepositoryLinks fixture = WebhooksCatalogFixtures.subjectTypesRepositoryLinks();

        assertThat(BitbucketSubjectTypesRepositoryLinksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSubjectTypesRepositoryLinksEventsIsCopied() {
        final BitbucketSubjectTypesRepositoryLinksEvents fixture =
                WebhooksCatalogFixtures.subjectTypesRepositoryLinksEvents();

        assertThat(BitbucketSubjectTypesRepositoryLinksEventsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSubjectTypesWorkspaceIsCopied() {
        final BitbucketSubjectTypesWorkspace fixture = WebhooksCatalogFixtures.subjectTypesWorkspace();

        assertThat(BitbucketSubjectTypesWorkspaceBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSubjectTypesWorkspaceLinksIsCopied() {
        final BitbucketSubjectTypesWorkspaceLinks fixture = WebhooksCatalogFixtures.subjectTypesWorkspaceLinks();

        assertThat(BitbucketSubjectTypesWorkspaceLinksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSubjectTypesWorkspaceLinksEventsIsCopied() {
        final BitbucketSubjectTypesWorkspaceLinksEvents fixture =
                WebhooksCatalogFixtures.subjectTypesWorkspaceLinksEvents();

        assertThat(BitbucketSubjectTypesWorkspaceLinksEventsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
