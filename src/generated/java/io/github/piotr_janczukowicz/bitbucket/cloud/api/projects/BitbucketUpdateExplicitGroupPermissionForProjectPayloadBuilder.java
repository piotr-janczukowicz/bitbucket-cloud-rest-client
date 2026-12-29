package io.github.piotr_janczukowicz.bitbucket.cloud.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketUpdateExplicitGroupPermissionForProjectPayloadBuilder {

    private BitbucketUpdateExplicitGroupPermissionForProjectPermission permission;

    private BitbucketUpdateExplicitGroupPermissionForProjectPayloadBuilder() {}

    public static BitbucketUpdateExplicitGroupPermissionForProjectPayloadBuilder builder() {
        return new BitbucketUpdateExplicitGroupPermissionForProjectPayloadBuilder();
    }

    public static BitbucketUpdateExplicitGroupPermissionForProjectPayloadBuilder builder(final BitbucketUpdateExplicitGroupPermissionForProjectPayload from) {
        return new BitbucketUpdateExplicitGroupPermissionForProjectPayloadBuilder()
                .permission(from.permission());
    }

    public BitbucketUpdateExplicitGroupPermissionForProjectPayloadBuilder permission(final BitbucketUpdateExplicitGroupPermissionForProjectPermission permission) {
        this.permission = permission;
        return this;
    }

    public BitbucketUpdateExplicitGroupPermissionForProjectPayload build() {
        return new BitbucketUpdateExplicitGroupPermissionForProjectPayload(permission);
    }
}
