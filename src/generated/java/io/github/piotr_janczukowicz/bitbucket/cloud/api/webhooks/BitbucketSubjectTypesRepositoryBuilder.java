package io.github.piotr_janczukowicz.bitbucket.cloud.api.webhooks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketSubjectTypesRepositoryBuilder {

    private BitbucketSubjectTypesRepositoryLinks links;

    private BitbucketSubjectTypesRepositoryBuilder() {}

    public static BitbucketSubjectTypesRepositoryBuilder builder() {
        return new BitbucketSubjectTypesRepositoryBuilder();
    }

    public static BitbucketSubjectTypesRepositoryBuilder builder(final BitbucketSubjectTypesRepository from) {
        return new BitbucketSubjectTypesRepositoryBuilder()
                .links(from.links());
    }

    public BitbucketSubjectTypesRepositoryBuilder links(final BitbucketSubjectTypesRepositoryLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketSubjectTypesRepository build() {
        return new BitbucketSubjectTypesRepository(links);
    }
}
