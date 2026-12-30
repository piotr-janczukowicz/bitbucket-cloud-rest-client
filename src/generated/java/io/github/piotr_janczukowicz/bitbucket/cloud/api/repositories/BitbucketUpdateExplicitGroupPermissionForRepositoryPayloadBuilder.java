package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketUpdateExplicitGroupPermissionForRepositoryPayloadBuilder {

    private BitbucketUpdateExplicitGroupPermissionForRepositoryPermission permission;

    private BitbucketUpdateExplicitGroupPermissionForRepositoryPayloadBuilder() {}

    public static BitbucketUpdateExplicitGroupPermissionForRepositoryPayloadBuilder builder() {
        return new BitbucketUpdateExplicitGroupPermissionForRepositoryPayloadBuilder();
    }

    public static BitbucketUpdateExplicitGroupPermissionForRepositoryPayloadBuilder builder(final BitbucketUpdateExplicitGroupPermissionForRepositoryPayload from) {
        return new BitbucketUpdateExplicitGroupPermissionForRepositoryPayloadBuilder()
                .permission(from.permission());
    }

    public BitbucketUpdateExplicitGroupPermissionForRepositoryPayloadBuilder permission(final BitbucketUpdateExplicitGroupPermissionForRepositoryPermission permission) {
        this.permission = permission;
        return this;
    }

    public BitbucketUpdateExplicitGroupPermissionForRepositoryPayload build() {
        return new BitbucketUpdateExplicitGroupPermissionForRepositoryPayload(permission);
    }
}
