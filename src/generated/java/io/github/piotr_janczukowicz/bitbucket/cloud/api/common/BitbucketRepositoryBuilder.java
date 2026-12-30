package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketRepositoryBuilder {

    private String type;
    private BitbucketRepositoryLinks links;
    private String uuid;
    private String fullName;
    private Boolean isPrivate;
    private BitbucketRepository parent;
    private BitbucketRepositoryScm scm;
    private BitbucketAccount owner;
    private String name;
    private String description;
    private Instant createdOn;
    private Instant updatedOn;
    private Long size;
    private String language;
    private Boolean hasIssues;
    private Boolean hasWiki;
    private BitbucketRepositoryForkPolicy forkPolicy;
    private Boolean enforcedSignedCommits;
    private BitbucketProject project;
    private BitbucketBranch mainbranch;
    private BitbucketWorkspace workspace;
    private Map<String, Object> additionalProperties;

    private BitbucketRepositoryBuilder() {}

    public static BitbucketRepositoryBuilder builder() {
        return new BitbucketRepositoryBuilder();
    }

    public static BitbucketRepositoryBuilder builder(final BitbucketRepository from) {
        return new BitbucketRepositoryBuilder()
                .type(from.type())
                .links(from.links())
                .uuid(from.uuid())
                .fullName(from.fullName())
                .isPrivate(from.isPrivate())
                .parent(from.parent())
                .scm(from.scm())
                .owner(from.owner())
                .name(from.name())
                .description(from.description())
                .createdOn(from.createdOn())
                .updatedOn(from.updatedOn())
                .size(from.size())
                .language(from.language())
                .hasIssues(from.hasIssues())
                .hasWiki(from.hasWiki())
                .forkPolicy(from.forkPolicy())
                .enforcedSignedCommits(from.enforcedSignedCommits())
                .project(from.project())
                .mainbranch(from.mainbranch())
                .workspace(from.workspace())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketRepositoryBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketRepositoryBuilder links(final BitbucketRepositoryLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketRepositoryBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketRepositoryBuilder fullName(final String fullName) {
        this.fullName = fullName;
        return this;
    }

    public BitbucketRepositoryBuilder isPrivate(final Boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public BitbucketRepositoryBuilder parent(final BitbucketRepository parent) {
        this.parent = parent;
        return this;
    }

    public BitbucketRepositoryBuilder scm(final BitbucketRepositoryScm scm) {
        this.scm = scm;
        return this;
    }

    public BitbucketRepositoryBuilder owner(final BitbucketAccount owner) {
        this.owner = owner;
        return this;
    }

    public BitbucketRepositoryBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketRepositoryBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public BitbucketRepositoryBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketRepositoryBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketRepositoryBuilder size(final Long size) {
        this.size = size;
        return this;
    }

    public BitbucketRepositoryBuilder language(final String language) {
        this.language = language;
        return this;
    }

    public BitbucketRepositoryBuilder hasIssues(final Boolean hasIssues) {
        this.hasIssues = hasIssues;
        return this;
    }

    public BitbucketRepositoryBuilder hasWiki(final Boolean hasWiki) {
        this.hasWiki = hasWiki;
        return this;
    }

    public BitbucketRepositoryBuilder forkPolicy(final BitbucketRepositoryForkPolicy forkPolicy) {
        this.forkPolicy = forkPolicy;
        return this;
    }

    public BitbucketRepositoryBuilder enforcedSignedCommits(final Boolean enforcedSignedCommits) {
        this.enforcedSignedCommits = enforcedSignedCommits;
        return this;
    }

    public BitbucketRepositoryBuilder project(final BitbucketProject project) {
        this.project = project;
        return this;
    }

    public BitbucketRepositoryBuilder mainbranch(final BitbucketBranch mainbranch) {
        this.mainbranch = mainbranch;
        return this;
    }

    public BitbucketRepositoryBuilder workspace(final BitbucketWorkspace workspace) {
        this.workspace = workspace;
        return this;
    }

    public BitbucketRepositoryBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketRepository build() {
        return new BitbucketRepository(type, links, uuid, fullName, isPrivate, parent, scm, owner, name, description, createdOn, updatedOn, size, language, hasIssues, hasWiki, forkPolicy, enforcedSignedCommits, project, mainbranch, workspace, additionalProperties);
    }
}
