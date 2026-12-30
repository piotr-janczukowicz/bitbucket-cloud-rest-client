package io.github.piotr_janczukowicz.bitbucket.cloud.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketGroup;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketProject;
import java.util.Map;

@Generated
public final class BitbucketProjectGroupPermissionBuilder {

    private String type;
    private BitbucketProjectGroupPermissionLinks links;
    private BitbucketProjectGroupPermissionLevel permission;
    private BitbucketGroup group;
    private BitbucketProject project;
    private Map<String, Object> additionalProperties;

    private BitbucketProjectGroupPermissionBuilder() {}

    public static BitbucketProjectGroupPermissionBuilder builder() {
        return new BitbucketProjectGroupPermissionBuilder();
    }

    public static BitbucketProjectGroupPermissionBuilder builder(final BitbucketProjectGroupPermission from) {
        return new BitbucketProjectGroupPermissionBuilder()
                .type(from.type())
                .links(from.links())
                .permission(from.permission())
                .group(from.group())
                .project(from.project())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketProjectGroupPermissionBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketProjectGroupPermissionBuilder links(final BitbucketProjectGroupPermissionLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketProjectGroupPermissionBuilder permission(final BitbucketProjectGroupPermissionLevel permission) {
        this.permission = permission;
        return this;
    }

    public BitbucketProjectGroupPermissionBuilder group(final BitbucketGroup group) {
        this.group = group;
        return this;
    }

    public BitbucketProjectGroupPermissionBuilder project(final BitbucketProject project) {
        this.project = project;
        return this;
    }

    public BitbucketProjectGroupPermissionBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketProjectGroupPermission build() {
        return new BitbucketProjectGroupPermission(type, links, permission, group, project, additionalProperties);
    }
}
