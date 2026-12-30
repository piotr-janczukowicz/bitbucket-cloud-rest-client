package io.github.piotr_janczukowicz.bitbucket.cloud.api.snippets;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketGetSnippetChangesBetweenVersionsFilterBuilder {

    private String path;

    private BitbucketGetSnippetChangesBetweenVersionsFilterBuilder() {}

    public static BitbucketGetSnippetChangesBetweenVersionsFilterBuilder builder() {
        return new BitbucketGetSnippetChangesBetweenVersionsFilterBuilder();
    }

    public static BitbucketGetSnippetChangesBetweenVersionsFilterBuilder builder(final BitbucketGetSnippetChangesBetweenVersionsFilter from) {
        return new BitbucketGetSnippetChangesBetweenVersionsFilterBuilder()
                .path(from.path());
    }

    public BitbucketGetSnippetChangesBetweenVersionsFilterBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public BitbucketGetSnippetChangesBetweenVersionsFilter build() {
        return new BitbucketGetSnippetChangesBetweenVersionsFilter(path);
    }
}
