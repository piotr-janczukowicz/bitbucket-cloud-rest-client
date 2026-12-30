package io.github.piotr_janczukowicz.bitbucket.cloud.api.webhooks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketSubjectTypesRepositoryLinksBuilder {

    private BitbucketSubjectTypesRepositoryLinksEvents events;

    private BitbucketSubjectTypesRepositoryLinksBuilder() {}

    public static BitbucketSubjectTypesRepositoryLinksBuilder builder() {
        return new BitbucketSubjectTypesRepositoryLinksBuilder();
    }

    public static BitbucketSubjectTypesRepositoryLinksBuilder builder(final BitbucketSubjectTypesRepositoryLinks from) {
        return new BitbucketSubjectTypesRepositoryLinksBuilder()
                .events(from.events());
    }

    public BitbucketSubjectTypesRepositoryLinksBuilder events(final BitbucketSubjectTypesRepositoryLinksEvents events) {
        this.events = events;
        return this;
    }

    public BitbucketSubjectTypesRepositoryLinks build() {
        return new BitbucketSubjectTypesRepositoryLinks(events);
    }
}
