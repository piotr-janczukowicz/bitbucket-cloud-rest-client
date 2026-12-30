package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRepository;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketUser;
import java.util.Map;

@Generated
public final class BitbucketRepositoryUserPermissionBuilder {

    private String type;
    private BitbucketRepositoryUserPermissionLevel permission;
    private BitbucketUser user;
    private BitbucketRepository repository;
    private BitbucketRepositoryUserPermissionLinks links;
    private Map<String, Object> additionalProperties;

    private BitbucketRepositoryUserPermissionBuilder() {}

    public static BitbucketRepositoryUserPermissionBuilder builder() {
        return new BitbucketRepositoryUserPermissionBuilder();
    }

    public static BitbucketRepositoryUserPermissionBuilder builder(final BitbucketRepositoryUserPermission from) {
        return new BitbucketRepositoryUserPermissionBuilder()
                .type(from.type())
                .permission(from.permission())
                .user(from.user())
                .repository(from.repository())
                .links(from.links())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketRepositoryUserPermissionBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketRepositoryUserPermissionBuilder permission(final BitbucketRepositoryUserPermissionLevel permission) {
        this.permission = permission;
        return this;
    }

    public BitbucketRepositoryUserPermissionBuilder user(final BitbucketUser user) {
        this.user = user;
        return this;
    }

    public BitbucketRepositoryUserPermissionBuilder repository(final BitbucketRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketRepositoryUserPermissionBuilder links(final BitbucketRepositoryUserPermissionLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketRepositoryUserPermissionBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketRepositoryUserPermission build() {
        return new BitbucketRepositoryUserPermission(type, permission, user, repository, links, additionalProperties);
    }
}
