package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketUpdateExplicitUserPermissionForRepositoryPayloadBuilder {

    private BitbucketUpdateExplicitGroupPermissionForRepositoryPermission permission;

    private BitbucketUpdateExplicitUserPermissionForRepositoryPayloadBuilder() {}

    public static BitbucketUpdateExplicitUserPermissionForRepositoryPayloadBuilder builder() {
        return new BitbucketUpdateExplicitUserPermissionForRepositoryPayloadBuilder();
    }

    public static BitbucketUpdateExplicitUserPermissionForRepositoryPayloadBuilder builder(final BitbucketUpdateExplicitUserPermissionForRepositoryPayload from) {
        return new BitbucketUpdateExplicitUserPermissionForRepositoryPayloadBuilder()
                .permission(from.permission());
    }

    public BitbucketUpdateExplicitUserPermissionForRepositoryPayloadBuilder permission(final BitbucketUpdateExplicitGroupPermissionForRepositoryPermission permission) {
        this.permission = permission;
        return this;
    }

    public BitbucketUpdateExplicitUserPermissionForRepositoryPayload build() {
        return new BitbucketUpdateExplicitUserPermissionForRepositoryPayload(permission);
    }
}
