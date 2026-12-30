package io.github.piotr_janczukowicz.bitbucket.cloud.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketProjectGroupPermissionLinksSelf(
        @Nullable String href, @Nullable String name) {}
