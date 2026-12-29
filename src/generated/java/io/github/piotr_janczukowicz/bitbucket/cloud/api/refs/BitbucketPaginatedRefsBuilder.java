package io.github.piotr_janczukowicz.bitbucket.cloud.api.refs;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRef;
import java.util.List;

@Generated
public final class BitbucketPaginatedRefsBuilder {

    private Integer size;
    private Integer page;
    private Integer pagelen;
    private String next;
    private String previous;
    private List<BitbucketRef> values;

    private BitbucketPaginatedRefsBuilder() {}

    public static BitbucketPaginatedRefsBuilder builder() {
        return new BitbucketPaginatedRefsBuilder();
    }

    public static BitbucketPaginatedRefsBuilder builder(final BitbucketPaginatedRefs from) {
        return new BitbucketPaginatedRefsBuilder()
                .size(from.size())
                .page(from.page())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous())
                .values(from.values());
    }

    public BitbucketPaginatedRefsBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedRefsBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedRefsBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedRefsBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedRefsBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedRefsBuilder values(final List<BitbucketRef> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedRefs build() {
        return new BitbucketPaginatedRefs(size, page, pagelen, next, previous, values);
    }
}
