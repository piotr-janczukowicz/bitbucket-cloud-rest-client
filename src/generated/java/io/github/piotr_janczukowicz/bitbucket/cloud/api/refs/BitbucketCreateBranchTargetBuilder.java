package io.github.piotr_janczukowicz.bitbucket.cloud.api.refs;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCreateBranchTargetBuilder {

    private String hash;

    private BitbucketCreateBranchTargetBuilder() {}

    public static BitbucketCreateBranchTargetBuilder builder() {
        return new BitbucketCreateBranchTargetBuilder();
    }

    public static BitbucketCreateBranchTargetBuilder builder(final BitbucketCreateBranchTarget from) {
        return new BitbucketCreateBranchTargetBuilder()
                .hash(from.hash());
    }

    public BitbucketCreateBranchTargetBuilder hash(final String hash) {
        this.hash = hash;
        return this;
    }

    public BitbucketCreateBranchTarget build() {
        return new BitbucketCreateBranchTarget(hash);
    }
}
