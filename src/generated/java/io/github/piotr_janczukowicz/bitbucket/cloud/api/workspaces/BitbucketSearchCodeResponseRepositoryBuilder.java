package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketSearchCodeResponseRepositoryBuilder {

    private String url;
    private String host;
    private String ns;
    private String name;

    private BitbucketSearchCodeResponseRepositoryBuilder() {}

    public static BitbucketSearchCodeResponseRepositoryBuilder builder() {
        return new BitbucketSearchCodeResponseRepositoryBuilder();
    }

    public static BitbucketSearchCodeResponseRepositoryBuilder builder(final BitbucketSearchCodeResponseRepository from) {
        return new BitbucketSearchCodeResponseRepositoryBuilder()
                .url(from.url())
                .host(from.host())
                .ns(from.ns())
                .name(from.name());
    }

    public BitbucketSearchCodeResponseRepositoryBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public BitbucketSearchCodeResponseRepositoryBuilder host(final String host) {
        this.host = host;
        return this;
    }

    public BitbucketSearchCodeResponseRepositoryBuilder ns(final String ns) {
        this.ns = ns;
        return this;
    }

    public BitbucketSearchCodeResponseRepositoryBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketSearchCodeResponseRepository build() {
        return new BitbucketSearchCodeResponseRepository(url, host, ns, name);
    }
}
