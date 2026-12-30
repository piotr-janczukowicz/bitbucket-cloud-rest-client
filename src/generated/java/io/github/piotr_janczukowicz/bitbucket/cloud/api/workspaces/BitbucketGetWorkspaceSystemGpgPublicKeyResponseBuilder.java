package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketGetWorkspaceSystemGpgPublicKeyResponseBuilder {

    private List<BitbucketGetWorkspaceSystemGpgPublicKeyResponseValue> values;

    private BitbucketGetWorkspaceSystemGpgPublicKeyResponseBuilder() {}

    public static BitbucketGetWorkspaceSystemGpgPublicKeyResponseBuilder builder() {
        return new BitbucketGetWorkspaceSystemGpgPublicKeyResponseBuilder();
    }

    public static BitbucketGetWorkspaceSystemGpgPublicKeyResponseBuilder builder(final BitbucketGetWorkspaceSystemGpgPublicKeyResponse from) {
        return new BitbucketGetWorkspaceSystemGpgPublicKeyResponseBuilder()
                .values(from.values());
    }

    public BitbucketGetWorkspaceSystemGpgPublicKeyResponseBuilder values(final List<BitbucketGetWorkspaceSystemGpgPublicKeyResponseValue> values) {
        this.values = values;
        return this;
    }

    public BitbucketGetWorkspaceSystemGpgPublicKeyResponse build() {
        return new BitbucketGetWorkspaceSystemGpgPublicKeyResponse(values);
    }
}
