package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMatches;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.BitbucketSchemaPatterns;
import io.github.piotr_janczukowicz.util.ListUtils;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record BitbucketCommit(
        @Nullable String type,
        @Nullable String hash,
        @Nullable Instant date,
        @Nullable BitbucketAuthor author,
        @Nullable BitbucketCommitter committer,
        @Nullable String message,
        @Nullable BitbucketCommitSummary summary,
        @Nullable List<BitbucketBaseCommit> parents,
        @Nullable BitbucketRepository repository,
        @Nullable List<BitbucketParticipant> participants,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties)
        implements BitbucketBaseCommit {
    private static final Set<String> NAMED_KEYS = Set.of(
            "type",
            "hash",
            "date",
            "author",
            "committer",
            "message",
            "summary",
            "parents",
            "repository",
            "participants");

    public BitbucketCommit {
        requireMatches(hash, BitbucketSchemaPatterns.HASH, "hash");
        parents = ListUtils.copy(parents);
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
