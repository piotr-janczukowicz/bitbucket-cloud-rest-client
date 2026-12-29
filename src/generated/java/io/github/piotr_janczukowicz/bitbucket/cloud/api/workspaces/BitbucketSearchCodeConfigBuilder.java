package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketSearchCodeConfigBuilder {

    private Integer maxResults;
    private BitbucketSearchCodeConfigSearchMode searchMode;

    private BitbucketSearchCodeConfigBuilder() {}

    public static BitbucketSearchCodeConfigBuilder builder() {
        return new BitbucketSearchCodeConfigBuilder();
    }

    public static BitbucketSearchCodeConfigBuilder builder(final BitbucketSearchCodeConfig from) {
        return new BitbucketSearchCodeConfigBuilder()
                .maxResults(from.maxResults())
                .searchMode(from.searchMode());
    }

    public BitbucketSearchCodeConfigBuilder maxResults(final Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }

    public BitbucketSearchCodeConfigBuilder searchMode(final BitbucketSearchCodeConfigSearchMode searchMode) {
        this.searchMode = searchMode;
        return this;
    }

    public BitbucketSearchCodeConfig build() {
        return new BitbucketSearchCodeConfig(maxResults, searchMode);
    }
}
