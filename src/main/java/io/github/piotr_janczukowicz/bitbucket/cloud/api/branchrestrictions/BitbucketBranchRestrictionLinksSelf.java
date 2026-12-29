package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchrestrictions;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketBranchRestrictionLinksSelf(
        @Nullable String href, @Nullable String name) {}
