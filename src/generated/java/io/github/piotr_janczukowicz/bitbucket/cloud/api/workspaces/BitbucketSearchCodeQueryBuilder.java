package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketSearchCodeQueryBuilder {

    private String searchTerm;
    private Map<String, Object> filters;

    private BitbucketSearchCodeQueryBuilder() {}

    public static BitbucketSearchCodeQueryBuilder builder() {
        return new BitbucketSearchCodeQueryBuilder();
    }

    public static BitbucketSearchCodeQueryBuilder builder(final BitbucketSearchCodeQuery from) {
        return new BitbucketSearchCodeQueryBuilder()
                .searchTerm(from.searchTerm())
                .filters(from.filters());
    }

    public BitbucketSearchCodeQueryBuilder searchTerm(final String searchTerm) {
        this.searchTerm = searchTerm;
        return this;
    }

    public BitbucketSearchCodeQueryBuilder filters(final Map<String, Object> filters) {
        this.filters = filters;
        return this;
    }

    public BitbucketSearchCodeQuery build() {
        return new BitbucketSearchCodeQuery(searchTerm, filters);
    }
}
