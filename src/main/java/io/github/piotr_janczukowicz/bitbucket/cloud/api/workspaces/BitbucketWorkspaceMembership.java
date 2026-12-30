package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketWorkspace;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketWorkspaceMembership(
        @Nullable String type,
        @Nullable BitbucketWorkspaceMembershipLinks links,
        @Nullable BitbucketAccount user,
        @Nullable BitbucketWorkspace workspace,
        @Nullable BitbucketWorkspaceMembershipPermission permission,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    public BitbucketWorkspaceMembership {
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
