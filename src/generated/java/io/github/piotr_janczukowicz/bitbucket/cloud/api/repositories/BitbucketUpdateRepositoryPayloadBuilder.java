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
public final class BitbucketUpdateRepositoryPayloadBuilder {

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

    private BitbucketUpdateRepositoryPayloadBuilder() {}

    public static BitbucketUpdateRepositoryPayloadBuilder builder() {
        return new BitbucketUpdateRepositoryPayloadBuilder();
    }

    public static BitbucketUpdateRepositoryPayloadBuilder builder(final BitbucketUpdateRepositoryPayload from) {
        return new BitbucketUpdateRepositoryPayloadBuilder()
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

    public BitbucketUpdateRepositoryPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketUpdateRepositoryPayloadBuilder links(final BitbucketRepositoryLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketUpdateRepositoryPayloadBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketUpdateRepositoryPayloadBuilder fullName(final String fullName) {
        this.fullName = fullName;
        return this;
    }

    public BitbucketUpdateRepositoryPayloadBuilder isPrivate(final Boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public BitbucketUpdateRepositoryPayloadBuilder parent(final BitbucketRepository parent) {
        this.parent = parent;
        return this;
    }

    public BitbucketUpdateRepositoryPayloadBuilder scm(final BitbucketRepositoryScm scm) {
        this.scm = scm;
        return this;
    }

    public BitbucketUpdateRepositoryPayloadBuilder owner(final BitbucketAccount owner) {
        this.owner = owner;
        return this;
    }

    public BitbucketUpdateRepositoryPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketUpdateRepositoryPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public BitbucketUpdateRepositoryPayloadBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketUpdateRepositoryPayloadBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketUpdateRepositoryPayloadBuilder size(final Long size) {
        this.size = size;
        return this;
    }

    public BitbucketUpdateRepositoryPayloadBuilder language(final String language) {
        this.language = language;
        return this;
    }

    public BitbucketUpdateRepositoryPayloadBuilder hasIssues(final Boolean hasIssues) {
        this.hasIssues = hasIssues;
        return this;
    }

    public BitbucketUpdateRepositoryPayloadBuilder hasWiki(final Boolean hasWiki) {
        this.hasWiki = hasWiki;
        return this;
    }

    public BitbucketUpdateRepositoryPayloadBuilder forkPolicy(final BitbucketRepositoryForkPolicy forkPolicy) {
        this.forkPolicy = forkPolicy;
        return this;
    }

    public BitbucketUpdateRepositoryPayloadBuilder enforcedSignedCommits(final Boolean enforcedSignedCommits) {
        this.enforcedSignedCommits = enforcedSignedCommits;
        return this;
    }

    public BitbucketUpdateRepositoryPayloadBuilder project(final BitbucketProject project) {
        this.project = project;
        return this;
    }

    public BitbucketUpdateRepositoryPayloadBuilder mainbranch(final BitbucketBranch mainbranch) {
        this.mainbranch = mainbranch;
        return this;
    }

    public BitbucketUpdateRepositoryPayloadBuilder workspace(final BitbucketWorkspace workspace) {
        this.workspace = workspace;
        return this;
    }

    public BitbucketUpdateRepositoryPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketUpdateRepositoryPayload build() {
        return new BitbucketUpdateRepositoryPayload(type, links, uuid, fullName, isPrivate, parent, scm, owner, name, description, createdOn, updatedOn, size, language, hasIssues, hasWiki, forkPolicy, enforcedSignedCommits, project, mainbranch, workspace, additionalProperties);
    }
}
