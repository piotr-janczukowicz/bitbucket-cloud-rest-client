package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketWorkspaceLinksBuilder {

    private BitbucketWorkspaceLinksAvatar avatar;
    private BitbucketWorkspaceLinksHtml html;
    private BitbucketWorkspaceLinksMembers members;
    private BitbucketWorkspaceLinksOwners owners;
    private BitbucketWorkspaceLinksProjects projects;
    private BitbucketWorkspaceLinksRepositories repositories;
    private BitbucketWorkspaceLinksSnippets snippets;
    private BitbucketWorkspaceLinksSelf self;

    private BitbucketWorkspaceLinksBuilder() {}

    public static BitbucketWorkspaceLinksBuilder builder() {
        return new BitbucketWorkspaceLinksBuilder();
    }

    public static BitbucketWorkspaceLinksBuilder builder(final BitbucketWorkspaceLinks from) {
        return new BitbucketWorkspaceLinksBuilder()
                .avatar(from.avatar())
                .html(from.html())
                .members(from.members())
                .owners(from.owners())
                .projects(from.projects())
                .repositories(from.repositories())
                .snippets(from.snippets())
                .self(from.self());
    }

    public BitbucketWorkspaceLinksBuilder avatar(final BitbucketWorkspaceLinksAvatar avatar) {
        this.avatar = avatar;
        return this;
    }

    public BitbucketWorkspaceLinksBuilder html(final BitbucketWorkspaceLinksHtml html) {
        this.html = html;
        return this;
    }

    public BitbucketWorkspaceLinksBuilder members(final BitbucketWorkspaceLinksMembers members) {
        this.members = members;
        return this;
    }

    public BitbucketWorkspaceLinksBuilder owners(final BitbucketWorkspaceLinksOwners owners) {
        this.owners = owners;
        return this;
    }

    public BitbucketWorkspaceLinksBuilder projects(final BitbucketWorkspaceLinksProjects projects) {
        this.projects = projects;
        return this;
    }

    public BitbucketWorkspaceLinksBuilder repositories(final BitbucketWorkspaceLinksRepositories repositories) {
        this.repositories = repositories;
        return this;
    }

    public BitbucketWorkspaceLinksBuilder snippets(final BitbucketWorkspaceLinksSnippets snippets) {
        this.snippets = snippets;
        return this;
    }

    public BitbucketWorkspaceLinksBuilder self(final BitbucketWorkspaceLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketWorkspaceLinks build() {
        return new BitbucketWorkspaceLinks(avatar, html, members, owners, projects, repositories, snippets, self);
    }
}
