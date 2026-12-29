package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketWorkspaceMembershipLinksBuilder {

    private BitbucketWorkspaceMembershipLinksSelf self;

    private BitbucketWorkspaceMembershipLinksBuilder() {}

    public static BitbucketWorkspaceMembershipLinksBuilder builder() {
        return new BitbucketWorkspaceMembershipLinksBuilder();
    }

    public static BitbucketWorkspaceMembershipLinksBuilder builder(final BitbucketWorkspaceMembershipLinks from) {
        return new BitbucketWorkspaceMembershipLinksBuilder()
                .self(from.self());
    }

    public BitbucketWorkspaceMembershipLinksBuilder self(final BitbucketWorkspaceMembershipLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketWorkspaceMembershipLinks build() {
        return new BitbucketWorkspaceMembershipLinks(self);
    }
}
