package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketUpdateExplicitUserPermissionForRepositoryPayload(
        BitbucketUpdateExplicitGroupPermissionForRepositoryPermission permission) {
    public BitbucketUpdateExplicitUserPermissionForRepositoryPayload {
        requireNonNull(permission, "permission");
    }
}
