package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketPaginatedDeployKeysBuilder {

    private Integer size;
    private Integer page;
    private Integer pagelen;
    private String next;
    private String previous;
    private List<BitbucketDeployKey> values;

    private BitbucketPaginatedDeployKeysBuilder() {}

    public static BitbucketPaginatedDeployKeysBuilder builder() {
        return new BitbucketPaginatedDeployKeysBuilder();
    }

    public static BitbucketPaginatedDeployKeysBuilder builder(final BitbucketPaginatedDeployKeys from) {
        return new BitbucketPaginatedDeployKeysBuilder()
                .size(from.size())
                .page(from.page())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous())
                .values(from.values());
    }

    public BitbucketPaginatedDeployKeysBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedDeployKeysBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedDeployKeysBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedDeployKeysBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedDeployKeysBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedDeployKeysBuilder values(final List<BitbucketDeployKey> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedDeployKeys build() {
        return new BitbucketPaginatedDeployKeys(size, page, pagelen, next, previous, values);
    }
}
