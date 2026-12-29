package io.github.piotr_janczukowicz.bitbucket.cloud.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketProject;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketUser;
import java.util.Map;

@Generated
public final class BitbucketProjectUserPermissionBuilder {

    private String type;
    private BitbucketProjectUserPermissionLinks links;
    private BitbucketProjectUserPermissionLevel permission;
    private BitbucketUser user;
    private BitbucketProject project;
    private Map<String, Object> additionalProperties;

    private BitbucketProjectUserPermissionBuilder() {}

    public static BitbucketProjectUserPermissionBuilder builder() {
        return new BitbucketProjectUserPermissionBuilder();
    }

    public static BitbucketProjectUserPermissionBuilder builder(final BitbucketProjectUserPermission from) {
        return new BitbucketProjectUserPermissionBuilder()
                .type(from.type())
                .links(from.links())
                .permission(from.permission())
                .user(from.user())
                .project(from.project())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketProjectUserPermissionBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketProjectUserPermissionBuilder links(final BitbucketProjectUserPermissionLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketProjectUserPermissionBuilder permission(final BitbucketProjectUserPermissionLevel permission) {
        this.permission = permission;
        return this;
    }

    public BitbucketProjectUserPermissionBuilder user(final BitbucketUser user) {
        this.user = user;
        return this;
    }

    public BitbucketProjectUserPermissionBuilder project(final BitbucketProject project) {
        this.project = project;
        return this;
    }

    public BitbucketProjectUserPermissionBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketProjectUserPermission build() {
        return new BitbucketProjectUserPermission(type, links, permission, user, project, additionalProperties);
    }
}
