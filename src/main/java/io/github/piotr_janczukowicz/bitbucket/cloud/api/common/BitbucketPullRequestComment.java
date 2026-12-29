package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.time.Instant;
import java.util.Map;
import java.util.Set;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record BitbucketPullRequestComment(
        @Nullable String type,
        @Nullable Long id,
        @Nullable Instant createdOn,
        @Nullable Instant updatedOn,
        @Nullable BitbucketPullRequestCommentContent content,
        @Nullable BitbucketAccount user,
        @Nullable Boolean deleted,
        @Nullable BitbucketComment parent,
        @Nullable BitbucketPullRequestCommentInline inline,
        @Nullable BitbucketPullRequestCommentLinks links,
        @Nullable BitbucketPullRequest pullrequest,
        @Nullable BitbucketCommentResolution resolution,
        @Nullable Boolean pending,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties)
        implements BitbucketComment {
    private static final Set<String> NAMED_KEYS = Set.of(
            "type",
            "id",
            "created_on",
            "updated_on",
            "content",
            "user",
            "deleted",
            "parent",
            "inline",
            "links",
            "pullrequest",
            "resolution",
            "pending");

    public BitbucketPullRequestComment {
        additionalProperties = MapUtils.orEmpty(additionalProperties);
        for (final String key : additionalProperties.keySet()) {
            if (NAMED_KEYS.contains(key)) {
                throw new IllegalArgumentException("additionalProperties must not hold the property " + key);
            }
        }
        additionalProperties = MapUtils.deepCopy(additionalProperties);
    }
}
