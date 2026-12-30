package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketBranch;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketProject;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRepository;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRepositoryForkPolicy;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRepositoryLinks;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRepositoryScm;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketWorkspace;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.time.Instant;
import java.util.Map;
import java.util.Set;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCreateRepositoryForkPayload(
        @Nullable String type,
        @Nullable BitbucketRepositoryLinks links,
        @Nullable String uuid,
        @Nullable String fullName,
        @Nullable Boolean isPrivate,
        @Nullable BitbucketRepository parent,
        @Nullable BitbucketRepositoryScm scm,
        @Nullable BitbucketAccount owner,
        @Nullable String name,
        @Nullable String description,
        @Nullable Instant createdOn,
        @Nullable Instant updatedOn,
        @Nullable Long size,
        @Nullable String language,
        @Nullable Boolean hasIssues,
        @Nullable Boolean hasWiki,
        @Nullable BitbucketRepositoryForkPolicy forkPolicy,
        @Nullable Boolean enforcedSignedCommits,
        @Nullable BitbucketProject project,
        @Nullable BitbucketBranch mainbranch,
        @Nullable BitbucketWorkspace workspace,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    private static final Set<String> NAMED_KEYS = Set.of(
            "type",
            "links",
            "uuid",
            "full_name",
            "is_private",
            "parent",
            "scm",
            "owner",
            "name",
            "description",
            "created_on",
            "updated_on",
            "size",
            "language",
            "has_issues",
            "has_wiki",
            "fork_policy",
            "enforced_signed_commits",
            "project",
            "mainbranch",
            "workspace");

    public BitbucketCreateRepositoryForkPayload {
        additionalProperties = MapUtils.orEmpty(additionalProperties);
        for (final String key : additionalProperties.keySet()) {
            if (NAMED_KEYS.contains(key)) {
                throw new IllegalArgumentException("additionalProperties must not hold the property " + key);
            }
        }
        additionalProperties = MapUtils.deepCopy(additionalProperties);
    }
}
