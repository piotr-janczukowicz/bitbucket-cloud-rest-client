package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineConfigurationSource;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineState;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineTarget;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineTrigger;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineVariable;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelinesPipelineLinks;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRepository;
import io.github.piotr_janczukowicz.util.ListUtils;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCreatePipelineForRepositoryPayload(
        @Nullable String type,
        @Nullable String uuid,
        @Nullable Integer buildNumber,
        @Nullable BitbucketAccount creator,
        @Nullable BitbucketRepository repository,
        @Nullable BitbucketPipelineTarget target,
        @Nullable BitbucketPipelineTrigger trigger,
        @Nullable BitbucketPipelineState state,
        @Nullable List<BitbucketPipelineVariable> variables,
        @Nullable Instant createdOn,
        @Nullable Instant completedOn,
        @Nullable Integer buildSecondsUsed,
        @Nullable List<BitbucketPipelineConfigurationSource> configurationSources,
        @Nullable BitbucketPipelinesPipelineLinks links,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    private static final Set<String> NAMED_KEYS = Set.of(
            "type",
            "uuid",
            "build_number",
            "creator",
            "repository",
            "target",
            "trigger",
            "state",
            "variables",
            "created_on",
            "completed_on",
            "build_seconds_used",
            "configuration_sources",
            "links");

    public BitbucketCreatePipelineForRepositoryPayload {
        variables = ListUtils.copy(variables);
        configurationSources = ListUtils.copy(configurationSources);
        additionalProperties = MapUtils.orEmpty(additionalProperties);
        for (final String key : additionalProperties.keySet()) {
            if (NAMED_KEYS.contains(key)) {
                throw new IllegalArgumentException("additionalProperties must not hold the property " + key);
            }
        }
        additionalProperties = MapUtils.deepCopy(additionalProperties);
    }
}
