package io.github.piotr_janczukowicz.bitbucket.cloud.api.webhooks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketSubjectTypesWorkspaceLinksBuilder {

    private BitbucketSubjectTypesWorkspaceLinksEvents events;

    private BitbucketSubjectTypesWorkspaceLinksBuilder() {}

    public static BitbucketSubjectTypesWorkspaceLinksBuilder builder() {
        return new BitbucketSubjectTypesWorkspaceLinksBuilder();
    }

    public static BitbucketSubjectTypesWorkspaceLinksBuilder builder(final BitbucketSubjectTypesWorkspaceLinks from) {
        return new BitbucketSubjectTypesWorkspaceLinksBuilder()
                .events(from.events());
    }

    public BitbucketSubjectTypesWorkspaceLinksBuilder events(final BitbucketSubjectTypesWorkspaceLinksEvents events) {
        this.events = events;
        return this;
    }

    public BitbucketSubjectTypesWorkspaceLinks build() {
        return new BitbucketSubjectTypesWorkspaceLinks(events);
    }
}
