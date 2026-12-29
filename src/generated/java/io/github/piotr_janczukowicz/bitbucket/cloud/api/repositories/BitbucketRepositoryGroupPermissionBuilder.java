package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketGroup;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRepository;
import java.util.Map;

@Generated
public final class BitbucketRepositoryGroupPermissionBuilder {

    private String type;
    private BitbucketRepositoryGroupPermissionLinks links;
    private BitbucketRepositoryGroupPermissionLevel permission;
    private BitbucketGroup group;
    private BitbucketRepository repository;
    private Map<String, Object> additionalProperties;

    private BitbucketRepositoryGroupPermissionBuilder() {}

    public static BitbucketRepositoryGroupPermissionBuilder builder() {
        return new BitbucketRepositoryGroupPermissionBuilder();
    }

    public static BitbucketRepositoryGroupPermissionBuilder builder(final BitbucketRepositoryGroupPermission from) {
        return new BitbucketRepositoryGroupPermissionBuilder()
                .type(from.type())
                .links(from.links())
                .permission(from.permission())
                .group(from.group())
                .repository(from.repository())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketRepositoryGroupPermissionBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketRepositoryGroupPermissionBuilder links(final BitbucketRepositoryGroupPermissionLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketRepositoryGroupPermissionBuilder permission(final BitbucketRepositoryGroupPermissionLevel permission) {
        this.permission = permission;
        return this;
    }

    public BitbucketRepositoryGroupPermissionBuilder group(final BitbucketGroup group) {
        this.group = group;
        return this;
    }

    public BitbucketRepositoryGroupPermissionBuilder repository(final BitbucketRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketRepositoryGroupPermissionBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketRepositoryGroupPermission build() {
        return new BitbucketRepositoryGroupPermission(type, links, permission, group, repository, additionalProperties);
    }
}
