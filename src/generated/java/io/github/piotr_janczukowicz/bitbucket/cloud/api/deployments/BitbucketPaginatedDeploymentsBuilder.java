package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketPaginatedDeploymentsBuilder {

    private Integer page;
    private List<BitbucketDeployment> values;
    private Integer size;
    private Integer pagelen;
    private String next;
    private String previous;

    private BitbucketPaginatedDeploymentsBuilder() {}

    public static BitbucketPaginatedDeploymentsBuilder builder() {
        return new BitbucketPaginatedDeploymentsBuilder();
    }

    public static BitbucketPaginatedDeploymentsBuilder builder(final BitbucketPaginatedDeployments from) {
        return new BitbucketPaginatedDeploymentsBuilder()
                .page(from.page())
                .values(from.values())
                .size(from.size())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous());
    }

    public BitbucketPaginatedDeploymentsBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedDeploymentsBuilder values(final List<BitbucketDeployment> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedDeploymentsBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedDeploymentsBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedDeploymentsBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedDeploymentsBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedDeployments build() {
        return new BitbucketPaginatedDeployments(page, values, size, pagelen, next, previous);
    }
}
