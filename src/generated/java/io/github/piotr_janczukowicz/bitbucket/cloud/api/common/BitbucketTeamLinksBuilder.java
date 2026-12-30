package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketTeamLinksBuilder {

    private BitbucketLink avatar;
    private BitbucketLink self;
    private BitbucketLink html;
    private BitbucketLink members;
    private BitbucketLink projects;
    private BitbucketLink repositories;
    private Map<String, Object> additionalProperties;

    private BitbucketTeamLinksBuilder() {}

    public static BitbucketTeamLinksBuilder builder() {
        return new BitbucketTeamLinksBuilder();
    }

    public static BitbucketTeamLinksBuilder builder(final BitbucketTeamLinks from) {
        return new BitbucketTeamLinksBuilder()
                .avatar(from.avatar())
                .self(from.self())
                .html(from.html())
                .members(from.members())
                .projects(from.projects())
                .repositories(from.repositories())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketTeamLinksBuilder avatar(final BitbucketLink avatar) {
        this.avatar = avatar;
        return this;
    }

    public BitbucketTeamLinksBuilder self(final BitbucketLink self) {
        this.self = self;
        return this;
    }

    public BitbucketTeamLinksBuilder html(final BitbucketLink html) {
        this.html = html;
        return this;
    }

    public BitbucketTeamLinksBuilder members(final BitbucketLink members) {
        this.members = members;
        return this;
    }

    public BitbucketTeamLinksBuilder projects(final BitbucketLink projects) {
        this.projects = projects;
        return this;
    }

    public BitbucketTeamLinksBuilder repositories(final BitbucketLink repositories) {
        this.repositories = repositories;
        return this;
    }

    public BitbucketTeamLinksBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketTeamLinks build() {
        return new BitbucketTeamLinks(avatar, self, html, members, projects, repositories, additionalProperties);
    }
}
