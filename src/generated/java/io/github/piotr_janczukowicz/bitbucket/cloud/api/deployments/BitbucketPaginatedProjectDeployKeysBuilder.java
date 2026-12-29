package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketPaginatedProjectDeployKeysBuilder {

    private Integer size;
    private Integer page;
    private Integer pagelen;
    private String next;
    private String previous;
    private List<BitbucketProjectDeployKey> values;

    private BitbucketPaginatedProjectDeployKeysBuilder() {}

    public static BitbucketPaginatedProjectDeployKeysBuilder builder() {
        return new BitbucketPaginatedProjectDeployKeysBuilder();
    }

    public static BitbucketPaginatedProjectDeployKeysBuilder builder(final BitbucketPaginatedProjectDeployKeys from) {
        return new BitbucketPaginatedProjectDeployKeysBuilder()
                .size(from.size())
                .page(from.page())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous())
                .values(from.values());
    }

    public BitbucketPaginatedProjectDeployKeysBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedProjectDeployKeysBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedProjectDeployKeysBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedProjectDeployKeysBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedProjectDeployKeysBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedProjectDeployKeysBuilder values(final List<BitbucketProjectDeployKey> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedProjectDeployKeys build() {
        return new BitbucketPaginatedProjectDeployKeys(size, page, pagelen, next, previous, values);
    }
}
