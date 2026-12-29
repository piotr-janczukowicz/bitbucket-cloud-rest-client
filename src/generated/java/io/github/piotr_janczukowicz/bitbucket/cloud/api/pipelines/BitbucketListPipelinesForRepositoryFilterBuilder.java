package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class BitbucketListPipelinesForRepositoryFilterBuilder {

    private String creatorUuid;
    private BitbucketListPipelinesForRepositoryTargetRefType targetRefType;
    private String targetRefName;
    private String targetBranch;
    private String targetCommitHash;
    private String targetSelectorPattern;
    private BitbucketListPipelinesForRepositoryTargetSelectorType targetSelectorType;
    private Instant createdOn;
    private BitbucketListPipelinesForRepositoryTriggerType triggerType;
    private BitbucketListPipelinesForRepositoryStatus status;
    private BitbucketListPipelinesForRepositorySort sort;
    private Integer page;

    private BitbucketListPipelinesForRepositoryFilterBuilder() {}

    public static BitbucketListPipelinesForRepositoryFilterBuilder builder() {
        return new BitbucketListPipelinesForRepositoryFilterBuilder();
    }

    public static BitbucketListPipelinesForRepositoryFilterBuilder builder(final BitbucketListPipelinesForRepositoryFilter from) {
        return new BitbucketListPipelinesForRepositoryFilterBuilder()
                .creatorUuid(from.creatorUuid())
                .targetRefType(from.targetRefType())
                .targetRefName(from.targetRefName())
                .targetBranch(from.targetBranch())
                .targetCommitHash(from.targetCommitHash())
                .targetSelectorPattern(from.targetSelectorPattern())
                .targetSelectorType(from.targetSelectorType())
                .createdOn(from.createdOn())
                .triggerType(from.triggerType())
                .status(from.status())
                .sort(from.sort())
                .page(from.page());
    }

    public BitbucketListPipelinesForRepositoryFilterBuilder creatorUuid(final String creatorUuid) {
        this.creatorUuid = creatorUuid;
        return this;
    }

    public BitbucketListPipelinesForRepositoryFilterBuilder targetRefType(final BitbucketListPipelinesForRepositoryTargetRefType targetRefType) {
        this.targetRefType = targetRefType;
        return this;
    }

    public BitbucketListPipelinesForRepositoryFilterBuilder targetRefName(final String targetRefName) {
        this.targetRefName = targetRefName;
        return this;
    }

    public BitbucketListPipelinesForRepositoryFilterBuilder targetBranch(final String targetBranch) {
        this.targetBranch = targetBranch;
        return this;
    }

    public BitbucketListPipelinesForRepositoryFilterBuilder targetCommitHash(final String targetCommitHash) {
        this.targetCommitHash = targetCommitHash;
        return this;
    }

    public BitbucketListPipelinesForRepositoryFilterBuilder targetSelectorPattern(final String targetSelectorPattern) {
        this.targetSelectorPattern = targetSelectorPattern;
        return this;
    }

    public BitbucketListPipelinesForRepositoryFilterBuilder targetSelectorType(final BitbucketListPipelinesForRepositoryTargetSelectorType targetSelectorType) {
        this.targetSelectorType = targetSelectorType;
        return this;
    }

    public BitbucketListPipelinesForRepositoryFilterBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketListPipelinesForRepositoryFilterBuilder triggerType(final BitbucketListPipelinesForRepositoryTriggerType triggerType) {
        this.triggerType = triggerType;
        return this;
    }

    public BitbucketListPipelinesForRepositoryFilterBuilder status(final BitbucketListPipelinesForRepositoryStatus status) {
        this.status = status;
        return this;
    }

    public BitbucketListPipelinesForRepositoryFilterBuilder sort(final BitbucketListPipelinesForRepositorySort sort) {
        this.sort = sort;
        return this;
    }

    public BitbucketListPipelinesForRepositoryFilterBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketListPipelinesForRepositoryFilter build() {
        return new BitbucketListPipelinesForRepositoryFilter(creatorUuid, targetRefType, targetRefName, targetBranch, targetCommitHash, targetSelectorPattern, targetSelectorType, createdOn, triggerType, status, sort, page);
    }
}
