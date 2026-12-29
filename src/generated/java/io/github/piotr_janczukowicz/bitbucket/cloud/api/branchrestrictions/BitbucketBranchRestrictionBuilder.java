package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchrestrictions;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketGroup;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketBranchRestrictionBuilder {

    private String type;
    private BitbucketBranchRestrictionLinks links;
    private Long id;
    private BitbucketBranchRestrictionKind kind;
    private BitbucketBranchRestrictionBranchMatchKind branchMatchKind;
    private BitbucketBranchRestrictionBranchType branchType;
    private String pattern;
    private List<String> pipelinesSourceBranches;
    private Integer value;
    private List<BitbucketAccount> users;
    private List<BitbucketGroup> groups;
    private Map<String, Object> additionalProperties;

    private BitbucketBranchRestrictionBuilder() {}

    public static BitbucketBranchRestrictionBuilder builder() {
        return new BitbucketBranchRestrictionBuilder();
    }

    public static BitbucketBranchRestrictionBuilder builder(final BitbucketBranchRestriction from) {
        return new BitbucketBranchRestrictionBuilder()
                .type(from.type())
                .links(from.links())
                .id(from.id())
                .kind(from.kind())
                .branchMatchKind(from.branchMatchKind())
                .branchType(from.branchType())
                .pattern(from.pattern())
                .pipelinesSourceBranches(from.pipelinesSourceBranches())
                .value(from.value())
                .users(from.users())
                .groups(from.groups())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketBranchRestrictionBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketBranchRestrictionBuilder links(final BitbucketBranchRestrictionLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketBranchRestrictionBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public BitbucketBranchRestrictionBuilder kind(final BitbucketBranchRestrictionKind kind) {
        this.kind = kind;
        return this;
    }

    public BitbucketBranchRestrictionBuilder branchMatchKind(final BitbucketBranchRestrictionBranchMatchKind branchMatchKind) {
        this.branchMatchKind = branchMatchKind;
        return this;
    }

    public BitbucketBranchRestrictionBuilder branchType(final BitbucketBranchRestrictionBranchType branchType) {
        this.branchType = branchType;
        return this;
    }

    public BitbucketBranchRestrictionBuilder pattern(final String pattern) {
        this.pattern = pattern;
        return this;
    }

    public BitbucketBranchRestrictionBuilder pipelinesSourceBranches(final List<String> pipelinesSourceBranches) {
        this.pipelinesSourceBranches = pipelinesSourceBranches;
        return this;
    }

    public BitbucketBranchRestrictionBuilder value(final Integer value) {
        this.value = value;
        return this;
    }

    public BitbucketBranchRestrictionBuilder users(final List<BitbucketAccount> users) {
        this.users = users;
        return this;
    }

    public BitbucketBranchRestrictionBuilder groups(final List<BitbucketGroup> groups) {
        this.groups = groups;
        return this;
    }

    public BitbucketBranchRestrictionBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketBranchRestriction build() {
        return new BitbucketBranchRestriction(type, links, id, kind, branchMatchKind, branchType, pattern, pipelinesSourceBranches, value, users, groups, additionalProperties);
    }
}
