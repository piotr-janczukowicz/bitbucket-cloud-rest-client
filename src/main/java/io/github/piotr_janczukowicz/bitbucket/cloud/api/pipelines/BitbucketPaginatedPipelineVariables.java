package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPipelineVariable;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketPaginatedPipelineVariables(
        @Nullable Integer page,
        @Nullable List<BitbucketPipelineVariable> values,
        @Nullable Integer size,
        @Nullable Integer pagelen,
        @Nullable String next,
        @Nullable String previous) {}
