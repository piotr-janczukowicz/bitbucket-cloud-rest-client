package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketWorkspaceAccessBuilder {

    private String type;
    private Boolean administrator;
    private BitbucketWorkspaceBase workspace;
    private Map<String, Object> additionalProperties;

    private BitbucketWorkspaceAccessBuilder() {}

    public static BitbucketWorkspaceAccessBuilder builder() {
        return new BitbucketWorkspaceAccessBuilder();
    }

    public static BitbucketWorkspaceAccessBuilder builder(final BitbucketWorkspaceAccess from) {
        return new BitbucketWorkspaceAccessBuilder()
                .type(from.type())
                .administrator(from.administrator())
                .workspace(from.workspace())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketWorkspaceAccessBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketWorkspaceAccessBuilder administrator(final Boolean administrator) {
        this.administrator = administrator;
        return this;
    }

    public BitbucketWorkspaceAccessBuilder workspace(final BitbucketWorkspaceBase workspace) {
        this.workspace = workspace;
        return this;
    }

    public BitbucketWorkspaceAccessBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketWorkspaceAccess build() {
        return new BitbucketWorkspaceAccess(type, administrator, workspace, additionalProperties);
    }
}
