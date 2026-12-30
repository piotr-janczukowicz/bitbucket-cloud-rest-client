package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequestEndpoint;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketPullRequestActivityUpdate(
        @Nullable String description,
        @Nullable String title,
        @Nullable BitbucketPullRequestEndpoint destination,
        @Nullable BitbucketPullRequestEndpoint source,
        @Nullable String reason,
        @Nullable BitbucketPullRequestActivityUpdateState state,
        @Nullable BitbucketAccount author,
        @Nullable Instant date) {}
