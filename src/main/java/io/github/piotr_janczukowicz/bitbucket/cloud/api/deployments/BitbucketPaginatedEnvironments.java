package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketPaginatedEnvironments(
        @Nullable Integer page,
        @Nullable List<BitbucketDeploymentEnvironment> values,
        @Nullable Integer size,
        @Nullable Integer pagelen,
        @Nullable String next,
        @Nullable String previous) {}
