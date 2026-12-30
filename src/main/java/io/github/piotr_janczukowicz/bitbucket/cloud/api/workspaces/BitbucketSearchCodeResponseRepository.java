package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketSearchCodeResponseRepository(
        @Nullable String url,
        @Nullable String host,
        @Nullable String ns,
        @Nullable String name) {}
