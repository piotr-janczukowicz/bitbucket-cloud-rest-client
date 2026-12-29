package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketGroupBuilder {

    private String type;
    private BitbucketGroupLinks links;
    private BitbucketAccount owner;
    private BitbucketWorkspace workspace;
    private String name;
    private String slug;
    private String fullSlug;
    private Map<String, Object> additionalProperties;

    private BitbucketGroupBuilder() {}

    public static BitbucketGroupBuilder builder() {
        return new BitbucketGroupBuilder();
    }

    public static BitbucketGroupBuilder builder(final BitbucketGroup from) {
        return new BitbucketGroupBuilder()
                .type(from.type())
                .links(from.links())
                .owner(from.owner())
                .workspace(from.workspace())
                .name(from.name())
                .slug(from.slug())
                .fullSlug(from.fullSlug())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketGroupBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketGroupBuilder links(final BitbucketGroupLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketGroupBuilder owner(final BitbucketAccount owner) {
        this.owner = owner;
        return this;
    }

    public BitbucketGroupBuilder workspace(final BitbucketWorkspace workspace) {
        this.workspace = workspace;
        return this;
    }

    public BitbucketGroupBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketGroupBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public BitbucketGroupBuilder fullSlug(final String fullSlug) {
        this.fullSlug = fullSlug;
        return this;
    }

    public BitbucketGroupBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketGroup build() {
        return new BitbucketGroup(type, links, owner, workspace, name, slug, fullSlug, additionalProperties);
    }
}
