package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketPipelineCacheContentUriBuilder {

    private String uri;

    private BitbucketPipelineCacheContentUriBuilder() {}

    public static BitbucketPipelineCacheContentUriBuilder builder() {
        return new BitbucketPipelineCacheContentUriBuilder();
    }

    public static BitbucketPipelineCacheContentUriBuilder builder(final BitbucketPipelineCacheContentUri from) {
        return new BitbucketPipelineCacheContentUriBuilder()
                .uri(from.uri());
    }

    public BitbucketPipelineCacheContentUriBuilder uri(final String uri) {
        this.uri = uri;
        return this;
    }

    public BitbucketPipelineCacheContentUri build() {
        return new BitbucketPipelineCacheContentUri(uri);
    }
}
