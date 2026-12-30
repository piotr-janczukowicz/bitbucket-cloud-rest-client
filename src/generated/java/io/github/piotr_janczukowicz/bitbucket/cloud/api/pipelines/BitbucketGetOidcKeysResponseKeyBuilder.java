package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketGetOidcKeysResponseKeyBuilder {

    private String kty;
    private String kid;
    private String use;
    private String alg;
    private String n;
    private String e;
    private Map<String, Object> additionalProperties;

    private BitbucketGetOidcKeysResponseKeyBuilder() {}

    public static BitbucketGetOidcKeysResponseKeyBuilder builder() {
        return new BitbucketGetOidcKeysResponseKeyBuilder();
    }

    public static BitbucketGetOidcKeysResponseKeyBuilder builder(final BitbucketGetOidcKeysResponseKey from) {
        return new BitbucketGetOidcKeysResponseKeyBuilder()
                .kty(from.kty())
                .kid(from.kid())
                .use(from.use())
                .alg(from.alg())
                .n(from.n())
                .e(from.e())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketGetOidcKeysResponseKeyBuilder kty(final String kty) {
        this.kty = kty;
        return this;
    }

    public BitbucketGetOidcKeysResponseKeyBuilder kid(final String kid) {
        this.kid = kid;
        return this;
    }

    public BitbucketGetOidcKeysResponseKeyBuilder use(final String use) {
        this.use = use;
        return this;
    }

    public BitbucketGetOidcKeysResponseKeyBuilder alg(final String alg) {
        this.alg = alg;
        return this;
    }

    public BitbucketGetOidcKeysResponseKeyBuilder n(final String n) {
        this.n = n;
        return this;
    }

    public BitbucketGetOidcKeysResponseKeyBuilder e(final String e) {
        this.e = e;
        return this;
    }

    public BitbucketGetOidcKeysResponseKeyBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketGetOidcKeysResponseKey build() {
        return new BitbucketGetOidcKeysResponseKey(kty, kid, use, alg, n, e, additionalProperties);
    }
}
