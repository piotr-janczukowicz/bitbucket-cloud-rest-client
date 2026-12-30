package io.github.piotr_janczukowicz.bitbucket.cloud.api.refs;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketTag;
import java.util.List;

@Generated
public final class BitbucketPaginatedTagsBuilder {

    private Integer size;
    private Integer page;
    private Integer pagelen;
    private String next;
    private String previous;
    private List<BitbucketTag> values;

    private BitbucketPaginatedTagsBuilder() {}

    public static BitbucketPaginatedTagsBuilder builder() {
        return new BitbucketPaginatedTagsBuilder();
    }

    public static BitbucketPaginatedTagsBuilder builder(final BitbucketPaginatedTags from) {
        return new BitbucketPaginatedTagsBuilder()
                .size(from.size())
                .page(from.page())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous())
                .values(from.values());
    }

    public BitbucketPaginatedTagsBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedTagsBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedTagsBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedTagsBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedTagsBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedTagsBuilder values(final List<BitbucketTag> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedTags build() {
        return new BitbucketPaginatedTags(size, page, pagelen, next, previous, values);
    }
}
