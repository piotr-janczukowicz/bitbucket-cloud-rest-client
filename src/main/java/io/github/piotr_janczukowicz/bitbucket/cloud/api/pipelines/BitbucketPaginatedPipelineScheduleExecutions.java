package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketPaginatedPipelineScheduleExecutions(
        @Nullable Integer page,
        @Nullable List<BitbucketPipelineScheduleExecution> values,
        @Nullable Integer size,
        @Nullable Integer pagelen,
        @Nullable String next,
        @Nullable String previous) {}
