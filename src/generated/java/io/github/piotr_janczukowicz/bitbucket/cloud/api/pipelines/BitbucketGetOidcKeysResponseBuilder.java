package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketGetOidcKeysResponseBuilder {

    private List<BitbucketGetOidcKeysResponseKey> keys;

    private BitbucketGetOidcKeysResponseBuilder() {}

    public static BitbucketGetOidcKeysResponseBuilder builder() {
        return new BitbucketGetOidcKeysResponseBuilder();
    }

    public static BitbucketGetOidcKeysResponseBuilder builder(final BitbucketGetOidcKeysResponse from) {
        return new BitbucketGetOidcKeysResponseBuilder()
                .keys(from.keys());
    }

    public BitbucketGetOidcKeysResponseBuilder keys(final List<BitbucketGetOidcKeysResponseKey> keys) {
        this.keys = keys;
        return this;
    }

    public BitbucketGetOidcKeysResponse build() {
        return new BitbucketGetOidcKeysResponse(keys);
    }
}
