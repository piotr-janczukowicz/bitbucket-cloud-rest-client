package io.github.piotr_janczukowicz.bitbucket.cloud.api.webhooks;

import java.util.List;

public final class WebhooksCatalogFixtures {

    private WebhooksCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static BitbucketHookEvent hookEvent() {
        return BitbucketHookEventBuilder.builder()
                .event(BitbucketHookEventEvent.ISSUE_COMMENT_CREATED)
                .category("category")
                .label("label")
                .description("description")
                .build();
    }

    public static BitbucketPaginatedHookEvents paginatedHookEvents() {
        return BitbucketPaginatedHookEventsBuilder.builder()
                .size(1)
                .page(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .values(List.of(hookEvent()))
                .build();
    }

    public static BitbucketSubjectTypes subjectTypes() {
        return BitbucketSubjectTypesBuilder.builder()
                .repository(subjectTypesRepository())
                .workspace(subjectTypesWorkspace())
                .build();
    }

    public static BitbucketSubjectTypesRepository subjectTypesRepository() {
        return BitbucketSubjectTypesRepositoryBuilder.builder()
                .links(subjectTypesRepositoryLinks())
                .build();
    }

    public static BitbucketSubjectTypesRepositoryLinks subjectTypesRepositoryLinks() {
        return BitbucketSubjectTypesRepositoryLinksBuilder.builder()
                .events(subjectTypesRepositoryLinksEvents())
                .build();
    }

    public static BitbucketSubjectTypesRepositoryLinksEvents subjectTypesRepositoryLinksEvents() {
        return BitbucketSubjectTypesRepositoryLinksEventsBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketSubjectTypesWorkspace subjectTypesWorkspace() {
        return BitbucketSubjectTypesWorkspaceBuilder.builder()
                .links(subjectTypesWorkspaceLinks())
                .build();
    }

    public static BitbucketSubjectTypesWorkspaceLinks subjectTypesWorkspaceLinks() {
        return BitbucketSubjectTypesWorkspaceLinksBuilder.builder()
                .events(subjectTypesWorkspaceLinksEvents())
                .build();
    }

    public static BitbucketSubjectTypesWorkspaceLinksEvents subjectTypesWorkspaceLinksEvents() {
        return BitbucketSubjectTypesWorkspaceLinksEventsBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }
}
