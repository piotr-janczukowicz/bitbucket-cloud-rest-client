package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchrestrictions;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketGroup;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketUpdateBranchRestrictionRulePayloadBuilder {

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

    private BitbucketUpdateBranchRestrictionRulePayloadBuilder() {}

    public static BitbucketUpdateBranchRestrictionRulePayloadBuilder builder() {
        return new BitbucketUpdateBranchRestrictionRulePayloadBuilder();
    }

    public static BitbucketUpdateBranchRestrictionRulePayloadBuilder builder(final BitbucketUpdateBranchRestrictionRulePayload from) {
        return new BitbucketUpdateBranchRestrictionRulePayloadBuilder()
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

    public BitbucketUpdateBranchRestrictionRulePayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketUpdateBranchRestrictionRulePayloadBuilder links(final BitbucketBranchRestrictionLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketUpdateBranchRestrictionRulePayloadBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public BitbucketUpdateBranchRestrictionRulePayloadBuilder kind(final BitbucketBranchRestrictionKind kind) {
        this.kind = kind;
        return this;
    }

    public BitbucketUpdateBranchRestrictionRulePayloadBuilder branchMatchKind(final BitbucketBranchRestrictionBranchMatchKind branchMatchKind) {
        this.branchMatchKind = branchMatchKind;
        return this;
    }

    public BitbucketUpdateBranchRestrictionRulePayloadBuilder branchType(final BitbucketBranchRestrictionBranchType branchType) {
        this.branchType = branchType;
        return this;
    }

    public BitbucketUpdateBranchRestrictionRulePayloadBuilder pattern(final String pattern) {
        this.pattern = pattern;
        return this;
    }

    public BitbucketUpdateBranchRestrictionRulePayloadBuilder pipelinesSourceBranches(final List<String> pipelinesSourceBranches) {
        this.pipelinesSourceBranches = pipelinesSourceBranches;
        return this;
    }

    public BitbucketUpdateBranchRestrictionRulePayloadBuilder value(final Integer value) {
        this.value = value;
        return this;
    }

    public BitbucketUpdateBranchRestrictionRulePayloadBuilder users(final List<BitbucketAccount> users) {
        this.users = users;
        return this;
    }

    public BitbucketUpdateBranchRestrictionRulePayloadBuilder groups(final List<BitbucketGroup> groups) {
        this.groups = groups;
        return this;
    }

    public BitbucketUpdateBranchRestrictionRulePayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketUpdateBranchRestrictionRulePayload build() {
        return new BitbucketUpdateBranchRestrictionRulePayload(type, links, id, kind, branchMatchKind, branchType, pattern, pipelinesSourceBranches, value, users, groups, additionalProperties);
    }
}
