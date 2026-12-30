package io.github.piotr_janczukowicz.bitbucket.cloud.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketListCommitsFilterBuilder {

    private List<String> include;
    private List<String> exclude;
    private String path;

    private BitbucketListCommitsFilterBuilder() {}

    public static BitbucketListCommitsFilterBuilder builder() {
        return new BitbucketListCommitsFilterBuilder();
    }

    public static BitbucketListCommitsFilterBuilder builder(final BitbucketListCommitsFilter from) {
        return new BitbucketListCommitsFilterBuilder()
                .include(from.include())
                .exclude(from.exclude())
                .path(from.path());
    }

    public BitbucketListCommitsFilterBuilder include(final List<String> include) {
        this.include = include;
        return this;
    }

    public BitbucketListCommitsFilterBuilder exclude(final List<String> exclude) {
        this.exclude = exclude;
        return this;
    }

    public BitbucketListCommitsFilterBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public BitbucketListCommitsFilter build() {
        return new BitbucketListCommitsFilter(include, exclude, path);
    }
}
