package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketPaginatedEnvironmentsBuilder {

    private Integer page;
    private List<BitbucketDeploymentEnvironment> values;
    private Integer size;
    private Integer pagelen;
    private String next;
    private String previous;

    private BitbucketPaginatedEnvironmentsBuilder() {}

    public static BitbucketPaginatedEnvironmentsBuilder builder() {
        return new BitbucketPaginatedEnvironmentsBuilder();
    }

    public static BitbucketPaginatedEnvironmentsBuilder builder(final BitbucketPaginatedEnvironments from) {
        return new BitbucketPaginatedEnvironmentsBuilder()
                .page(from.page())
                .values(from.values())
                .size(from.size())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous());
    }

    public BitbucketPaginatedEnvironmentsBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedEnvironmentsBuilder values(final List<BitbucketDeploymentEnvironment> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedEnvironmentsBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedEnvironmentsBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedEnvironmentsBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedEnvironmentsBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedEnvironments build() {
        return new BitbucketPaginatedEnvironments(page, values, size, pagelen, next, previous);
    }
}
