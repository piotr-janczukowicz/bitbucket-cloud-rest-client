package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchrestrictions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketGroup;
import io.github.piotr_janczukowicz.util.ListUtils;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketUpdateBranchRestrictionRulePayload(
        @Nullable String type,
        @Nullable BitbucketBranchRestrictionLinks links,
        @Nullable Long id,
        BitbucketBranchRestrictionKind kind,
        BitbucketBranchRestrictionBranchMatchKind branchMatchKind,
        @Nullable BitbucketBranchRestrictionBranchType branchType,
        String pattern,
        @Nullable List<String> pipelinesSourceBranches,
        @Nullable Integer value,
        @Nullable List<BitbucketAccount> users,
        @Nullable List<BitbucketGroup> groups,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    private static final Set<String> NAMED_KEYS = Set.of(
            "type",
            "links",
            "id",
            "kind",
            "branch_match_kind",
            "branch_type",
            "pattern",
            "pipelines_source_branches",
            "value",
            "users",
            "groups");

    public BitbucketUpdateBranchRestrictionRulePayload {
        requireNonNull(kind, "kind");
        requireNonNull(branchMatchKind, "branchMatchKind");
        requireNonNull(pattern, "pattern");
        pipelinesSourceBranches = ListUtils.copy(pipelinesSourceBranches);
        users = ListUtils.copy(users);
        groups = ListUtils.copy(groups);
        additionalProperties = MapUtils.orEmpty(additionalProperties);
        for (final String key : additionalProperties.keySet()) {
            if (NAMED_KEYS.contains(key)) {
                throw new IllegalArgumentException("additionalProperties must not hold the property " + key);
            }
        }
        additionalProperties = MapUtils.deepCopy(additionalProperties);
    }
}
