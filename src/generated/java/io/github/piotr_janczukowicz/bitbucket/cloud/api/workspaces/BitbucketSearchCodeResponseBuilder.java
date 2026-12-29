package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketSearchCodeResponseBuilder {

    private String id;
    private BitbucketSearchCodeResponsePagination pagination;
    private List<BitbucketSearchCodeResponseRepository> repositories;
    private List<BitbucketSearchCodeResponseMatchedFile> matchedFiles;
    private BitbucketSearchCodeResponseMetadata metadata;

    private BitbucketSearchCodeResponseBuilder() {}

    public static BitbucketSearchCodeResponseBuilder builder() {
        return new BitbucketSearchCodeResponseBuilder();
    }

    public static BitbucketSearchCodeResponseBuilder builder(final BitbucketSearchCodeResponse from) {
        return new BitbucketSearchCodeResponseBuilder()
                .id(from.id())
                .pagination(from.pagination())
                .repositories(from.repositories())
                .matchedFiles(from.matchedFiles())
                .metadata(from.metadata());
    }

    public BitbucketSearchCodeResponseBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public BitbucketSearchCodeResponseBuilder pagination(final BitbucketSearchCodeResponsePagination pagination) {
        this.pagination = pagination;
        return this;
    }

    public BitbucketSearchCodeResponseBuilder repositories(final List<BitbucketSearchCodeResponseRepository> repositories) {
        this.repositories = repositories;
        return this;
    }

    public BitbucketSearchCodeResponseBuilder matchedFiles(final List<BitbucketSearchCodeResponseMatchedFile> matchedFiles) {
        this.matchedFiles = matchedFiles;
        return this;
    }

    public BitbucketSearchCodeResponseBuilder metadata(final BitbucketSearchCodeResponseMetadata metadata) {
        this.metadata = metadata;
        return this;
    }

    public BitbucketSearchCodeResponse build() {
        return new BitbucketSearchCodeResponse(id, pagination, repositories, matchedFiles, metadata);
    }
}
