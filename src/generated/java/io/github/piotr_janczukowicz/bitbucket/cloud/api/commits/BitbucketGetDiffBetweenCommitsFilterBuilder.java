package io.github.piotr_janczukowicz.bitbucket.cloud.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketGetDiffBetweenCommitsFilterBuilder {

    private Integer context;
    private List<String> path;
    private Boolean ignoreWhitespace;
    private Boolean binary;
    private Boolean renames;
    private Boolean merge;
    private Boolean topic;

    private BitbucketGetDiffBetweenCommitsFilterBuilder() {}

    public static BitbucketGetDiffBetweenCommitsFilterBuilder builder() {
        return new BitbucketGetDiffBetweenCommitsFilterBuilder();
    }

    public static BitbucketGetDiffBetweenCommitsFilterBuilder builder(final BitbucketGetDiffBetweenCommitsFilter from) {
        return new BitbucketGetDiffBetweenCommitsFilterBuilder()
                .context(from.context())
                .path(from.path())
                .ignoreWhitespace(from.ignoreWhitespace())
                .binary(from.binary())
                .renames(from.renames())
                .merge(from.merge())
                .topic(from.topic());
    }

    public BitbucketGetDiffBetweenCommitsFilterBuilder context(final Integer context) {
        this.context = context;
        return this;
    }

    public BitbucketGetDiffBetweenCommitsFilterBuilder path(final List<String> path) {
        this.path = path;
        return this;
    }

    public BitbucketGetDiffBetweenCommitsFilterBuilder ignoreWhitespace(final Boolean ignoreWhitespace) {
        this.ignoreWhitespace = ignoreWhitespace;
        return this;
    }

    public BitbucketGetDiffBetweenCommitsFilterBuilder binary(final Boolean binary) {
        this.binary = binary;
        return this;
    }

    public BitbucketGetDiffBetweenCommitsFilterBuilder renames(final Boolean renames) {
        this.renames = renames;
        return this;
    }

    public BitbucketGetDiffBetweenCommitsFilterBuilder merge(final Boolean merge) {
        this.merge = merge;
        return this;
    }

    public BitbucketGetDiffBetweenCommitsFilterBuilder topic(final Boolean topic) {
        this.topic = topic;
        return this;
    }

    public BitbucketGetDiffBetweenCommitsFilter build() {
        return new BitbucketGetDiffBetweenCommitsFilter(context, path, ignoreWhitespace, binary, renames, merge, topic);
    }
}
