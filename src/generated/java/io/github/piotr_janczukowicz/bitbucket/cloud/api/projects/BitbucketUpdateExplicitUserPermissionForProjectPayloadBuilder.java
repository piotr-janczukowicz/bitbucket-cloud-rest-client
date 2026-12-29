package io.github.piotr_janczukowicz.bitbucket.cloud.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketUpdateExplicitUserPermissionForProjectPayloadBuilder {

    private BitbucketUpdateExplicitGroupPermissionForProjectPermission permission;

    private BitbucketUpdateExplicitUserPermissionForProjectPayloadBuilder() {}

    public static BitbucketUpdateExplicitUserPermissionForProjectPayloadBuilder builder() {
        return new BitbucketUpdateExplicitUserPermissionForProjectPayloadBuilder();
    }

    public static BitbucketUpdateExplicitUserPermissionForProjectPayloadBuilder builder(final BitbucketUpdateExplicitUserPermissionForProjectPayload from) {
        return new BitbucketUpdateExplicitUserPermissionForProjectPayloadBuilder()
                .permission(from.permission());
    }

    public BitbucketUpdateExplicitUserPermissionForProjectPayloadBuilder permission(final BitbucketUpdateExplicitGroupPermissionForProjectPermission permission) {
        this.permission = permission;
        return this;
    }

    public BitbucketUpdateExplicitUserPermissionForProjectPayload build() {
        return new BitbucketUpdateExplicitUserPermissionForProjectPayload(permission);
    }
}
