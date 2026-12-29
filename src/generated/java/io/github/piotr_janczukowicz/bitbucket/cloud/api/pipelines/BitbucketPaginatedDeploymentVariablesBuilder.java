package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketPaginatedDeploymentVariablesBuilder {

    private Integer page;
    private List<BitbucketDeploymentVariable> values;
    private Integer size;
    private Integer pagelen;
    private String next;
    private String previous;

    private BitbucketPaginatedDeploymentVariablesBuilder() {}

    public static BitbucketPaginatedDeploymentVariablesBuilder builder() {
        return new BitbucketPaginatedDeploymentVariablesBuilder();
    }

    public static BitbucketPaginatedDeploymentVariablesBuilder builder(final BitbucketPaginatedDeploymentVariables from) {
        return new BitbucketPaginatedDeploymentVariablesBuilder()
                .page(from.page())
                .values(from.values())
                .size(from.size())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous());
    }

    public BitbucketPaginatedDeploymentVariablesBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedDeploymentVariablesBuilder values(final List<BitbucketDeploymentVariable> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedDeploymentVariablesBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedDeploymentVariablesBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedDeploymentVariablesBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedDeploymentVariablesBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedDeploymentVariables build() {
        return new BitbucketPaginatedDeploymentVariables(page, values, size, pagelen, next, previous);
    }
}
