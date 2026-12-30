package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireAtLeast;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketParticipant;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequestEndpoint;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequestLinks;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequestMergeCommit;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequestRendered;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequestState;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequestSummary;
import io.github.piotr_janczukowicz.util.ListUtils;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketUpdatePullRequestPayload(
        @Nullable String type,
        @Nullable BitbucketPullRequestLinks links,
        @Nullable Long id,
        @Nullable String title,
        @Nullable BitbucketPullRequestRendered rendered,
        @Nullable BitbucketPullRequestSummary summary,
        @Nullable BitbucketPullRequestState state,
        @Nullable BitbucketAccount author,
        @Nullable BitbucketPullRequestEndpoint source,
        @Nullable BitbucketPullRequestEndpoint destination,
        @Nullable BitbucketPullRequestMergeCommit mergeCommit,
        @Nullable Integer commentCount,
        @Nullable Integer taskCount,
        @Nullable Boolean closeSourceBranch,
        @Nullable BitbucketAccount closedBy,
        @Nullable String reason,
        @Nullable Instant createdOn,
        @Nullable Instant updatedOn,
        @Nullable Instant closedOn,
        @Nullable List<BitbucketAccount> reviewers,
        @Nullable List<BitbucketParticipant> participants,
        @Nullable Boolean draft,
        @Nullable Boolean queued,
        @Nullable String description,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    private static final Set<String> NAMED_KEYS = Set.of(
            "type",
            "links",
            "id",
            "title",
            "rendered",
            "summary",
            "state",
            "author",
            "source",
            "destination",
            "merge_commit",
            "comment_count",
            "task_count",
            "close_source_branch",
            "closed_by",
            "reason",
            "created_on",
            "updated_on",
            "closed_on",
            "reviewers",
            "participants",
            "draft",
            "queued",
            "description");

    public BitbucketUpdatePullRequestPayload {
        requireAtLeast(commentCount, 0, "commentCount");
        requireAtLeast(taskCount, 0, "taskCount");
        reviewers = ListUtils.copy(reviewers);
        participants = ListUtils.copy(participants);
        additionalProperties = MapUtils.orEmpty(additionalProperties);
        for (final String key : additionalProperties.keySet()) {
            if (NAMED_KEYS.contains(key)) {
                throw new IllegalArgumentException("additionalProperties must not hold the property " + key);
            }
        }
        additionalProperties = MapUtils.deepCopy(additionalProperties);
    }
}
