package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketListRepositoryPullRequestActivityLogResponse(
        @Nullable Integer pagelen,
        @Nullable String next,
        @Nullable List<BitbucketPullRequestActivity> values) {}
