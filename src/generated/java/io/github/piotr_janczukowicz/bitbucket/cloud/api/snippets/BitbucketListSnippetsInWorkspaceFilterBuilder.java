package io.github.piotr_janczukowicz.bitbucket.cloud.api.snippets;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketListSnippetsInWorkspaceFilterBuilder {

    private BitbucketListSnippetsInWorkspaceRole role;

    private BitbucketListSnippetsInWorkspaceFilterBuilder() {}

    public static BitbucketListSnippetsInWorkspaceFilterBuilder builder() {
        return new BitbucketListSnippetsInWorkspaceFilterBuilder();
    }

    public static BitbucketListSnippetsInWorkspaceFilterBuilder builder(final BitbucketListSnippetsInWorkspaceFilter from) {
        return new BitbucketListSnippetsInWorkspaceFilterBuilder()
                .role(from.role());
    }

    public BitbucketListSnippetsInWorkspaceFilterBuilder role(final BitbucketListSnippetsInWorkspaceRole role) {
        this.role = role;
        return this;
    }

    public BitbucketListSnippetsInWorkspaceFilter build() {
        return new BitbucketListSnippetsInWorkspaceFilter(role);
    }
}
