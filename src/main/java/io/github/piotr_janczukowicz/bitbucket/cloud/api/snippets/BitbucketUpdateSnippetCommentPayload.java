package io.github.piotr_janczukowicz.bitbucket.cloud.api.snippets;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketComment;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippet;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippetCommentContent;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippetCommentInline;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippetCommentLinks;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.time.Instant;
import java.util.Map;
import java.util.Set;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketUpdateSnippetCommentPayload(
        @Nullable String type,
        @Nullable Long id,
        @Nullable Instant createdOn,
        @Nullable Instant updatedOn,
        @Nullable BitbucketSnippetCommentContent content,
        @Nullable BitbucketAccount user,
        @Nullable Boolean deleted,
        @Nullable BitbucketComment parent,
        @Nullable BitbucketSnippetCommentInline inline,
        @Nullable BitbucketSnippetCommentLinks links,
        @Nullable BitbucketSnippet snippet,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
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
            "snippet");

    public BitbucketUpdateSnippetCommentPayload {
        additionalProperties = MapUtils.orEmpty(additionalProperties);
        for (final String key : additionalProperties.keySet()) {
            if (NAMED_KEYS.contains(key)) {
                throw new IllegalArgumentException("additionalProperties must not hold the property " + key);
            }
        }
        additionalProperties = MapUtils.deepCopy(additionalProperties);
    }
}
