package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketPullRequestEndpointBranchBuilder {

    private String name;
    private List<BitbucketPullRequestEndpointBranchMergeStrategy> mergeStrategies;
    private String defaultMergeStrategy;

    private BitbucketPullRequestEndpointBranchBuilder() {}

    public static BitbucketPullRequestEndpointBranchBuilder builder() {
        return new BitbucketPullRequestEndpointBranchBuilder();
    }

    public static BitbucketPullRequestEndpointBranchBuilder builder(final BitbucketPullRequestEndpointBranch from) {
        return new BitbucketPullRequestEndpointBranchBuilder()
                .name(from.name())
                .mergeStrategies(from.mergeStrategies())
                .defaultMergeStrategy(from.defaultMergeStrategy());
    }

    public BitbucketPullRequestEndpointBranchBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketPullRequestEndpointBranchBuilder mergeStrategies(final List<BitbucketPullRequestEndpointBranchMergeStrategy> mergeStrategies) {
        this.mergeStrategies = mergeStrategies;
        return this;
    }

    public BitbucketPullRequestEndpointBranchBuilder defaultMergeStrategy(final String defaultMergeStrategy) {
        this.defaultMergeStrategy = defaultMergeStrategy;
        return this;
    }

    public BitbucketPullRequestEndpointBranch build() {
        return new BitbucketPullRequestEndpointBranch(name, mergeStrategies, defaultMergeStrategy);
    }
}
