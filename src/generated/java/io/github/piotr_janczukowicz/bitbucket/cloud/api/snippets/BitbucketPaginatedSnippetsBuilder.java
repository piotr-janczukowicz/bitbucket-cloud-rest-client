package io.github.piotr_janczukowicz.bitbucket.cloud.api.snippets;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippet;
import java.util.List;

@Generated
public final class BitbucketPaginatedSnippetsBuilder {

    private Integer size;
    private Integer page;
    private Integer pagelen;
    private String next;
    private String previous;
    private List<BitbucketSnippet> values;

    private BitbucketPaginatedSnippetsBuilder() {}

    public static BitbucketPaginatedSnippetsBuilder builder() {
        return new BitbucketPaginatedSnippetsBuilder();
    }

    public static BitbucketPaginatedSnippetsBuilder builder(final BitbucketPaginatedSnippets from) {
        return new BitbucketPaginatedSnippetsBuilder()
                .size(from.size())
                .page(from.page())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous())
                .values(from.values());
    }

    public BitbucketPaginatedSnippetsBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedSnippetsBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedSnippetsBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedSnippetsBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedSnippetsBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedSnippetsBuilder values(final List<BitbucketSnippet> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedSnippets build() {
        return new BitbucketPaginatedSnippets(size, page, pagelen, next, previous, values);
    }
}
