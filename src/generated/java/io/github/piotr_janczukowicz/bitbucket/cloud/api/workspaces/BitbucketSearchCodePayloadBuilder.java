package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketSearchCodePayloadBuilder {

    private BitbucketSearchCodeQuery query;
    private BitbucketSearchCodeConfig config;
    private String requestId;
    private BitbucketSearchCodePagination pagination;

    private BitbucketSearchCodePayloadBuilder() {}

    public static BitbucketSearchCodePayloadBuilder builder() {
        return new BitbucketSearchCodePayloadBuilder();
    }

    public static BitbucketSearchCodePayloadBuilder builder(final BitbucketSearchCodePayload from) {
        return new BitbucketSearchCodePayloadBuilder()
                .query(from.query())
                .config(from.config())
                .requestId(from.requestId())
                .pagination(from.pagination());
    }

    public BitbucketSearchCodePayloadBuilder query(final BitbucketSearchCodeQuery query) {
        this.query = query;
        return this;
    }

    public BitbucketSearchCodePayloadBuilder config(final BitbucketSearchCodeConfig config) {
        this.config = config;
        return this;
    }

    public BitbucketSearchCodePayloadBuilder requestId(final String requestId) {
        this.requestId = requestId;
        return this;
    }

    public BitbucketSearchCodePayloadBuilder pagination(final BitbucketSearchCodePagination pagination) {
        this.pagination = pagination;
        return this;
    }

    public BitbucketSearchCodePayload build() {
        return new BitbucketSearchCodePayload(query, config, requestId, pagination);
    }
}
