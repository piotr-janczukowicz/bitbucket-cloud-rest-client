package io.github.piotr_janczukowicz.bitbucket.cloud.api.snippets;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippetComment;
import java.util.List;

@Generated
public final class BitbucketPaginatedSnippetCommentsBuilder {

    private Integer size;
    private Integer page;
    private Integer pagelen;
    private String next;
    private String previous;
    private List<BitbucketSnippetComment> values;

    private BitbucketPaginatedSnippetCommentsBuilder() {}

    public static BitbucketPaginatedSnippetCommentsBuilder builder() {
        return new BitbucketPaginatedSnippetCommentsBuilder();
    }

    public static BitbucketPaginatedSnippetCommentsBuilder builder(final BitbucketPaginatedSnippetComments from) {
        return new BitbucketPaginatedSnippetCommentsBuilder()
                .size(from.size())
                .page(from.page())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous())
                .values(from.values());
    }

    public BitbucketPaginatedSnippetCommentsBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedSnippetCommentsBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedSnippetCommentsBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedSnippetCommentsBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedSnippetCommentsBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedSnippetCommentsBuilder values(final List<BitbucketSnippetComment> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedSnippetComments build() {
        return new BitbucketPaginatedSnippetComments(size, page, pagelen, next, previous, values);
    }
}
