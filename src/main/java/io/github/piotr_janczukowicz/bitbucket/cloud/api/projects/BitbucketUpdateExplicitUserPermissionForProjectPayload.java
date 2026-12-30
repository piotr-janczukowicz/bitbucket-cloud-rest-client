package io.github.piotr_janczukowicz.bitbucket.cloud.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketUpdateExplicitUserPermissionForProjectPayload(
        BitbucketUpdateExplicitGroupPermissionForProjectPermission permission) {
    public BitbucketUpdateExplicitUserPermissionForProjectPayload {
        requireNonNull(permission, "permission");
    }
}
