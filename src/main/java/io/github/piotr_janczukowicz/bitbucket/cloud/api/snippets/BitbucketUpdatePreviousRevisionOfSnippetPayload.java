package io.github.piotr_janczukowicz.bitbucket.cloud.api.snippets;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippetFile;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippetScm;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.time.Instant;
import java.util.Map;
import java.util.Set;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketUpdatePreviousRevisionOfSnippetPayload(
        @Nullable String type,
        @Nullable String id,
        @Nullable String title,
        @Nullable BitbucketSnippetScm scm,
        @Nullable Instant createdOn,
        @Nullable Instant updatedOn,
        @Nullable BitbucketAccount owner,
        @Nullable BitbucketAccount creator,
        @Nullable Boolean isPrivate,
        @Nullable Map<String, BitbucketSnippetFile> files,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    private static final Set<String> NAMED_KEYS =
            Set.of("type", "id", "title", "scm", "created_on", "updated_on", "owner", "creator", "is_private", "files");

    public BitbucketUpdatePreviousRevisionOfSnippetPayload {
        files = MapUtils.copy(files);
        additionalProperties = MapUtils.orEmpty(additionalProperties);
        for (final String key : additionalProperties.keySet()) {
            if (NAMED_KEYS.contains(key)) {
                throw new IllegalArgumentException("additionalProperties must not hold the property " + key);
            }
        }
        additionalProperties = MapUtils.deepCopy(additionalProperties);
    }
}
