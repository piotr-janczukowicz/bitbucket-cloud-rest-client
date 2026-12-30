package io.github.piotr_janczukowicz.bitbucket.cloud.api.snippets;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketListSnippetCommentsFilterBuilder {

    private String sort;

    private BitbucketListSnippetCommentsFilterBuilder() {}

    public static BitbucketListSnippetCommentsFilterBuilder builder() {
        return new BitbucketListSnippetCommentsFilterBuilder();
    }

    public static BitbucketListSnippetCommentsFilterBuilder builder(final BitbucketListSnippetCommentsFilter from) {
        return new BitbucketListSnippetCommentsFilterBuilder().sort(from.sort());
    }

    public BitbucketListSnippetCommentsFilterBuilder sort(final String sort) {
        this.sort = sort;
        return this;
    }

    public BitbucketListSnippetCommentsFilter build() {
        return new BitbucketListSnippetCommentsFilter(sort);
    }
}
