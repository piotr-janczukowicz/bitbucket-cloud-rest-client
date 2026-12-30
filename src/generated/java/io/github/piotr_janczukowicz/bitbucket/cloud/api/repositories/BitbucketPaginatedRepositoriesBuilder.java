package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRepository;
import java.util.List;

@Generated
public final class BitbucketPaginatedRepositoriesBuilder {

    private Integer size;
    private Integer page;
    private Integer pagelen;
    private String next;
    private String previous;
    private List<BitbucketRepository> values;

    private BitbucketPaginatedRepositoriesBuilder() {}

    public static BitbucketPaginatedRepositoriesBuilder builder() {
        return new BitbucketPaginatedRepositoriesBuilder();
    }

    public static BitbucketPaginatedRepositoriesBuilder builder(final BitbucketPaginatedRepositories from) {
        return new BitbucketPaginatedRepositoriesBuilder()
                .size(from.size())
                .page(from.page())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous())
                .values(from.values());
    }

    public BitbucketPaginatedRepositoriesBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedRepositoriesBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedRepositoriesBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedRepositoriesBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedRepositoriesBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedRepositoriesBuilder values(final List<BitbucketRepository> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedRepositories build() {
        return new BitbucketPaginatedRepositories(size, page, pagelen, next, previous, values);
    }
}
