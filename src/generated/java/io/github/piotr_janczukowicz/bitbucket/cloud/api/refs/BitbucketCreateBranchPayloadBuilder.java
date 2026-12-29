package io.github.piotr_janczukowicz.bitbucket.cloud.api.refs;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCreateBranchPayloadBuilder {

    private String name;
    private BitbucketCreateBranchTarget target;

    private BitbucketCreateBranchPayloadBuilder() {}

    public static BitbucketCreateBranchPayloadBuilder builder() {
        return new BitbucketCreateBranchPayloadBuilder();
    }

    public static BitbucketCreateBranchPayloadBuilder builder(final BitbucketCreateBranchPayload from) {
        return new BitbucketCreateBranchPayloadBuilder()
                .name(from.name())
                .target(from.target());
    }

    public BitbucketCreateBranchPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketCreateBranchPayloadBuilder target(final BitbucketCreateBranchTarget target) {
        this.target = target;
        return this;
    }

    public BitbucketCreateBranchPayload build() {
        return new BitbucketCreateBranchPayload(name, target);
    }
}
