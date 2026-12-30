package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketDeleteRepositoryPipelineCachesFilterBuilder {

    private String name;

    private BitbucketDeleteRepositoryPipelineCachesFilterBuilder() {}

    public static BitbucketDeleteRepositoryPipelineCachesFilterBuilder builder() {
        return new BitbucketDeleteRepositoryPipelineCachesFilterBuilder();
    }

    public static BitbucketDeleteRepositoryPipelineCachesFilterBuilder builder(final BitbucketDeleteRepositoryPipelineCachesFilter from) {
        return new BitbucketDeleteRepositoryPipelineCachesFilterBuilder()
                .name(from.name());
    }

    public BitbucketDeleteRepositoryPipelineCachesFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketDeleteRepositoryPipelineCachesFilter build() {
        return new BitbucketDeleteRepositoryPipelineCachesFilter(name);
    }
}
