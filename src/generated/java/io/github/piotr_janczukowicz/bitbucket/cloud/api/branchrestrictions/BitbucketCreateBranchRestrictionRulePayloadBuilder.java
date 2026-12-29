package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchrestrictions;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketGroup;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketCreateBranchRestrictionRulePayloadBuilder {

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

    private BitbucketCreateBranchRestrictionRulePayloadBuilder() {}

    public static BitbucketCreateBranchRestrictionRulePayloadBuilder builder() {
        return new BitbucketCreateBranchRestrictionRulePayloadBuilder();
    }

    public static BitbucketCreateBranchRestrictionRulePayloadBuilder builder(final BitbucketCreateBranchRestrictionRulePayload from) {
        return new BitbucketCreateBranchRestrictionRulePayloadBuilder()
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

    public BitbucketCreateBranchRestrictionRulePayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCreateBranchRestrictionRulePayloadBuilder links(final BitbucketBranchRestrictionLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCreateBranchRestrictionRulePayloadBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public BitbucketCreateBranchRestrictionRulePayloadBuilder kind(final BitbucketBranchRestrictionKind kind) {
        this.kind = kind;
        return this;
    }

    public BitbucketCreateBranchRestrictionRulePayloadBuilder branchMatchKind(final BitbucketBranchRestrictionBranchMatchKind branchMatchKind) {
        this.branchMatchKind = branchMatchKind;
        return this;
    }

    public BitbucketCreateBranchRestrictionRulePayloadBuilder branchType(final BitbucketBranchRestrictionBranchType branchType) {
        this.branchType = branchType;
        return this;
    }

    public BitbucketCreateBranchRestrictionRulePayloadBuilder pattern(final String pattern) {
        this.pattern = pattern;
        return this;
    }

    public BitbucketCreateBranchRestrictionRulePayloadBuilder pipelinesSourceBranches(final List<String> pipelinesSourceBranches) {
        this.pipelinesSourceBranches = pipelinesSourceBranches;
        return this;
    }

    public BitbucketCreateBranchRestrictionRulePayloadBuilder value(final Integer value) {
        this.value = value;
        return this;
    }

    public BitbucketCreateBranchRestrictionRulePayloadBuilder users(final List<BitbucketAccount> users) {
        this.users = users;
        return this;
    }

    public BitbucketCreateBranchRestrictionRulePayloadBuilder groups(final List<BitbucketGroup> groups) {
        this.groups = groups;
        return this;
    }

    public BitbucketCreateBranchRestrictionRulePayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCreateBranchRestrictionRulePayload build() {
        return new BitbucketCreateBranchRestrictionRulePayload(type, links, id, kind, branchMatchKind, branchType, pattern, pipelinesSourceBranches, value, users, groups, additionalProperties);
    }
}
