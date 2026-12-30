package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketBranchBuilder {

    private String type;
    private BitbucketBranchLinks links;
    private String name;
    private BitbucketCommit target;
    private List<BitbucketBranchMergeStrategy> mergeStrategies;
    private String defaultMergeStrategy;
    private Map<String, Object> additionalProperties;

    private BitbucketBranchBuilder() {}

    public static BitbucketBranchBuilder builder() {
        return new BitbucketBranchBuilder();
    }

    public static BitbucketBranchBuilder builder(final BitbucketBranch from) {
        return new BitbucketBranchBuilder()
                .type(from.type())
                .links(from.links())
                .name(from.name())
                .target(from.target())
                .mergeStrategies(from.mergeStrategies())
                .defaultMergeStrategy(from.defaultMergeStrategy())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketBranchBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketBranchBuilder links(final BitbucketBranchLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketBranchBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketBranchBuilder target(final BitbucketCommit target) {
        this.target = target;
        return this;
    }

    public BitbucketBranchBuilder mergeStrategies(final List<BitbucketBranchMergeStrategy> mergeStrategies) {
        this.mergeStrategies = mergeStrategies;
        return this;
    }

    public BitbucketBranchBuilder defaultMergeStrategy(final String defaultMergeStrategy) {
        this.defaultMergeStrategy = defaultMergeStrategy;
        return this;
    }

    public BitbucketBranchBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketBranch build() {
        return new BitbucketBranch(type, links, name, target, mergeStrategies, defaultMergeStrategy, additionalProperties);
    }
}
