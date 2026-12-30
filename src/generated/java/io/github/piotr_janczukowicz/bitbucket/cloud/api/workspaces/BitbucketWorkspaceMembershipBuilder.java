package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketWorkspace;
import java.util.Map;

@Generated
public final class BitbucketWorkspaceMembershipBuilder {

    private String type;
    private BitbucketWorkspaceMembershipLinks links;
    private BitbucketAccount user;
    private BitbucketWorkspace workspace;
    private BitbucketWorkspaceMembershipPermission permission;
    private Map<String, Object> additionalProperties;

    private BitbucketWorkspaceMembershipBuilder() {}

    public static BitbucketWorkspaceMembershipBuilder builder() {
        return new BitbucketWorkspaceMembershipBuilder();
    }

    public static BitbucketWorkspaceMembershipBuilder builder(final BitbucketWorkspaceMembership from) {
        return new BitbucketWorkspaceMembershipBuilder()
                .type(from.type())
                .links(from.links())
                .user(from.user())
                .workspace(from.workspace())
                .permission(from.permission())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketWorkspaceMembershipBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketWorkspaceMembershipBuilder links(final BitbucketWorkspaceMembershipLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketWorkspaceMembershipBuilder user(final BitbucketAccount user) {
        this.user = user;
        return this;
    }

    public BitbucketWorkspaceMembershipBuilder workspace(final BitbucketWorkspace workspace) {
        this.workspace = workspace;
        return this;
    }

    public BitbucketWorkspaceMembershipBuilder permission(final BitbucketWorkspaceMembershipPermission permission) {
        this.permission = permission;
        return this;
    }

    public BitbucketWorkspaceMembershipBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketWorkspaceMembership build() {
        return new BitbucketWorkspaceMembership(type, links, user, workspace, permission, additionalProperties);
    }
}
