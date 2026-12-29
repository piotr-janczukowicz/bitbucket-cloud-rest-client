package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketWorkspaceLinks(
        @Nullable BitbucketWorkspaceLinksAvatar avatar,
        @Nullable BitbucketWorkspaceLinksHtml html,
        @Nullable BitbucketWorkspaceLinksMembers members,
        @Nullable BitbucketWorkspaceLinksOwners owners,
        @Nullable BitbucketWorkspaceLinksProjects projects,
        @Nullable BitbucketWorkspaceLinksRepositories repositories,
        @Nullable BitbucketWorkspaceLinksSnippets snippets,
        @Nullable BitbucketWorkspaceLinksSelf self) {}
