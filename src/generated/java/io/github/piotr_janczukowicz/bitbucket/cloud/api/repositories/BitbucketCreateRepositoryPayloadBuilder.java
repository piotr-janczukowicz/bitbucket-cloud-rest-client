package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketBranch;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketProject;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRepository;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRepositoryForkPolicy;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRepositoryLinks;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRepositoryScm;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketWorkspace;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketCreateRepositoryPayloadBuilder {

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

    private BitbucketCreateRepositoryPayloadBuilder() {}

    public static BitbucketCreateRepositoryPayloadBuilder builder() {
        return new BitbucketCreateRepositoryPayloadBuilder();
    }

    public static BitbucketCreateRepositoryPayloadBuilder builder(final BitbucketCreateRepositoryPayload from) {
        return new BitbucketCreateRepositoryPayloadBuilder()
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

    public BitbucketCreateRepositoryPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCreateRepositoryPayloadBuilder links(final BitbucketRepositoryLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCreateRepositoryPayloadBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketCreateRepositoryPayloadBuilder fullName(final String fullName) {
        this.fullName = fullName;
        return this;
    }

    public BitbucketCreateRepositoryPayloadBuilder isPrivate(final Boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public BitbucketCreateRepositoryPayloadBuilder parent(final BitbucketRepository parent) {
        this.parent = parent;
        return this;
    }

    public BitbucketCreateRepositoryPayloadBuilder scm(final BitbucketRepositoryScm scm) {
        this.scm = scm;
        return this;
    }

    public BitbucketCreateRepositoryPayloadBuilder owner(final BitbucketAccount owner) {
        this.owner = owner;
        return this;
    }

    public BitbucketCreateRepositoryPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCreateRepositoryPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public BitbucketCreateRepositoryPayloadBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketCreateRepositoryPayloadBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketCreateRepositoryPayloadBuilder size(final Long size) {
        this.size = size;
        return this;
    }

    public BitbucketCreateRepositoryPayloadBuilder language(final String language) {
        this.language = language;
        return this;
    }

    public BitbucketCreateRepositoryPayloadBuilder hasIssues(final Boolean hasIssues) {
        this.hasIssues = hasIssues;
        return this;
    }

    public BitbucketCreateRepositoryPayloadBuilder hasWiki(final Boolean hasWiki) {
        this.hasWiki = hasWiki;
        return this;
    }

    public BitbucketCreateRepositoryPayloadBuilder forkPolicy(final BitbucketRepositoryForkPolicy forkPolicy) {
        this.forkPolicy = forkPolicy;
        return this;
    }

    public BitbucketCreateRepositoryPayloadBuilder enforcedSignedCommits(final Boolean enforcedSignedCommits) {
        this.enforcedSignedCommits = enforcedSignedCommits;
        return this;
    }

    public BitbucketCreateRepositoryPayloadBuilder project(final BitbucketProject project) {
        this.project = project;
        return this;
    }

    public BitbucketCreateRepositoryPayloadBuilder mainbranch(final BitbucketBranch mainbranch) {
        this.mainbranch = mainbranch;
        return this;
    }

    public BitbucketCreateRepositoryPayloadBuilder workspace(final BitbucketWorkspace workspace) {
        this.workspace = workspace;
        return this;
    }

    public BitbucketCreateRepositoryPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCreateRepositoryPayload build() {
        return new BitbucketCreateRepositoryPayload(type, links, uuid, fullName, isPrivate, parent, scm, owner, name, description, createdOn, updatedOn, size, language, hasIssues, hasWiki, forkPolicy, enforcedSignedCommits, project, mainbranch, workspace, additionalProperties);
    }
}
