package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketRepositoryPermissionBuilder {

    private String type;
    private BitbucketRepositoryPermissionLevel permission;
    private BitbucketUser user;
    private BitbucketRepository repository;
    private Map<String, Object> additionalProperties;

    private BitbucketRepositoryPermissionBuilder() {}

    public static BitbucketRepositoryPermissionBuilder builder() {
        return new BitbucketRepositoryPermissionBuilder();
    }

    public static BitbucketRepositoryPermissionBuilder builder(final BitbucketRepositoryPermission from) {
        return new BitbucketRepositoryPermissionBuilder()
                .type(from.type())
                .permission(from.permission())
                .user(from.user())
                .repository(from.repository())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketRepositoryPermissionBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketRepositoryPermissionBuilder permission(final BitbucketRepositoryPermissionLevel permission) {
        this.permission = permission;
        return this;
    }

    public BitbucketRepositoryPermissionBuilder user(final BitbucketUser user) {
        this.user = user;
        return this;
    }

    public BitbucketRepositoryPermissionBuilder repository(final BitbucketRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketRepositoryPermissionBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketRepositoryPermission build() {
        return new BitbucketRepositoryPermission(type, permission, user, repository, additionalProperties);
    }
}
