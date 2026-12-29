package io.github.piotr_janczukowicz.bitbucket.cloud.api.webhooks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketSubjectTypesWorkspaceBuilder {

    private BitbucketSubjectTypesWorkspaceLinks links;

    private BitbucketSubjectTypesWorkspaceBuilder() {}

    public static BitbucketSubjectTypesWorkspaceBuilder builder() {
        return new BitbucketSubjectTypesWorkspaceBuilder();
    }

    public static BitbucketSubjectTypesWorkspaceBuilder builder(final BitbucketSubjectTypesWorkspace from) {
        return new BitbucketSubjectTypesWorkspaceBuilder()
                .links(from.links());
    }

    public BitbucketSubjectTypesWorkspaceBuilder links(final BitbucketSubjectTypesWorkspaceLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketSubjectTypesWorkspace build() {
        return new BitbucketSubjectTypesWorkspace(links);
    }
}
