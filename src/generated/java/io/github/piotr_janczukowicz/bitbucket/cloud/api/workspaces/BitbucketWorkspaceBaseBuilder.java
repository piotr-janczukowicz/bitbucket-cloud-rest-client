package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketWorkspaceBaseBuilder {

    private String type;
    private BitbucketWorkspaceBaseLinks links;
    private String uuid;
    private String slug;
    private Map<String, Object> additionalProperties;

    private BitbucketWorkspaceBaseBuilder() {}

    public static BitbucketWorkspaceBaseBuilder builder() {
        return new BitbucketWorkspaceBaseBuilder();
    }

    public static BitbucketWorkspaceBaseBuilder builder(final BitbucketWorkspaceBase from) {
        return new BitbucketWorkspaceBaseBuilder()
                .type(from.type())
                .links(from.links())
                .uuid(from.uuid())
                .slug(from.slug())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketWorkspaceBaseBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketWorkspaceBaseBuilder links(final BitbucketWorkspaceBaseLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketWorkspaceBaseBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketWorkspaceBaseBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public BitbucketWorkspaceBaseBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketWorkspaceBase build() {
        return new BitbucketWorkspaceBase(type, links, uuid, slug, additionalProperties);
    }
}
