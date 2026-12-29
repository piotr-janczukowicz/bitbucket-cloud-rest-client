package io.github.piotr_janczukowicz.bitbucket.cloud.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketListDiffStatsBetweenCommitsFilterBuilder {

    private Boolean ignoreWhitespace;
    private Boolean merge;
    private List<String> path;
    private Boolean renames;
    private Boolean topic;

    private BitbucketListDiffStatsBetweenCommitsFilterBuilder() {}

    public static BitbucketListDiffStatsBetweenCommitsFilterBuilder builder() {
        return new BitbucketListDiffStatsBetweenCommitsFilterBuilder();
    }

    public static BitbucketListDiffStatsBetweenCommitsFilterBuilder builder(
            final BitbucketListDiffStatsBetweenCommitsFilter from) {
        return new BitbucketListDiffStatsBetweenCommitsFilterBuilder()
                .ignoreWhitespace(from.ignoreWhitespace())
                .merge(from.merge())
                .path(from.path())
                .renames(from.renames())
                .topic(from.topic());
    }

    public BitbucketListDiffStatsBetweenCommitsFilterBuilder ignoreWhitespace(final Boolean ignoreWhitespace) {
        this.ignoreWhitespace = ignoreWhitespace;
        return this;
    }

    public BitbucketListDiffStatsBetweenCommitsFilterBuilder merge(final Boolean merge) {
        this.merge = merge;
        return this;
    }

    public BitbucketListDiffStatsBetweenCommitsFilterBuilder path(final List<String> path) {
        this.path = path;
        return this;
    }

    public BitbucketListDiffStatsBetweenCommitsFilterBuilder renames(final Boolean renames) {
        this.renames = renames;
        return this;
    }

    public BitbucketListDiffStatsBetweenCommitsFilterBuilder topic(final Boolean topic) {
        this.topic = topic;
        return this;
    }

    public BitbucketListDiffStatsBetweenCommitsFilter build() {
        return new BitbucketListDiffStatsBetweenCommitsFilter(ignoreWhitespace, merge, path, renames, topic);
    }
}
