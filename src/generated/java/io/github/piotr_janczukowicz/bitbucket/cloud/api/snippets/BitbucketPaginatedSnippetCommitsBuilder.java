package io.github.piotr_janczukowicz.bitbucket.cloud.api.snippets;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippetCommit;
import java.util.List;

@Generated
public final class BitbucketPaginatedSnippetCommitsBuilder {

    private Integer size;
    private Integer page;
    private Integer pagelen;
    private String next;
    private String previous;
    private List<BitbucketSnippetCommit> values;

    private BitbucketPaginatedSnippetCommitsBuilder() {}

    public static BitbucketPaginatedSnippetCommitsBuilder builder() {
        return new BitbucketPaginatedSnippetCommitsBuilder();
    }

    public static BitbucketPaginatedSnippetCommitsBuilder builder(final BitbucketPaginatedSnippetCommits from) {
        return new BitbucketPaginatedSnippetCommitsBuilder()
                .size(from.size())
                .page(from.page())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous())
                .values(from.values());
    }

    public BitbucketPaginatedSnippetCommitsBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedSnippetCommitsBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedSnippetCommitsBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedSnippetCommitsBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedSnippetCommitsBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedSnippetCommitsBuilder values(final List<BitbucketSnippetCommit> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedSnippetCommits build() {
        return new BitbucketPaginatedSnippetCommits(size, page, pagelen, next, previous, values);
    }
}
