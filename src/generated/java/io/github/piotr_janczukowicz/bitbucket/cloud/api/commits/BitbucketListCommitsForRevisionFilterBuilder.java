package io.github.piotr_janczukowicz.bitbucket.cloud.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketListCommitsForRevisionFilterBuilder {

    private List<String> include;
    private List<String> exclude;
    private String path;

    private BitbucketListCommitsForRevisionFilterBuilder() {}

    public static BitbucketListCommitsForRevisionFilterBuilder builder() {
        return new BitbucketListCommitsForRevisionFilterBuilder();
    }

    public static BitbucketListCommitsForRevisionFilterBuilder builder(final BitbucketListCommitsForRevisionFilter from) {
        return new BitbucketListCommitsForRevisionFilterBuilder()
                .include(from.include())
                .exclude(from.exclude())
                .path(from.path());
    }

    public BitbucketListCommitsForRevisionFilterBuilder include(final List<String> include) {
        this.include = include;
        return this;
    }

    public BitbucketListCommitsForRevisionFilterBuilder exclude(final List<String> exclude) {
        this.exclude = exclude;
        return this;
    }

    public BitbucketListCommitsForRevisionFilterBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public BitbucketListCommitsForRevisionFilter build() {
        return new BitbucketListCommitsForRevisionFilter(include, exclude, path);
    }
}
