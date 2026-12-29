package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketBranchingModelSettingsLinksSelf(
        @Nullable String href, @Nullable String name) {}
