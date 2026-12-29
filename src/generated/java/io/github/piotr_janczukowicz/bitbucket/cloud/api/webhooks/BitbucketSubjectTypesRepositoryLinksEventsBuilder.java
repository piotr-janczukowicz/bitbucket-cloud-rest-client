package io.github.piotr_janczukowicz.bitbucket.cloud.api.webhooks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketSubjectTypesRepositoryLinksEventsBuilder {

    private String href;
    private String name;

    private BitbucketSubjectTypesRepositoryLinksEventsBuilder() {}

    public static BitbucketSubjectTypesRepositoryLinksEventsBuilder builder() {
        return new BitbucketSubjectTypesRepositoryLinksEventsBuilder();
    }

    public static BitbucketSubjectTypesRepositoryLinksEventsBuilder builder(final BitbucketSubjectTypesRepositoryLinksEvents from) {
        return new BitbucketSubjectTypesRepositoryLinksEventsBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketSubjectTypesRepositoryLinksEventsBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketSubjectTypesRepositoryLinksEventsBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketSubjectTypesRepositoryLinksEvents build() {
        return new BitbucketSubjectTypesRepositoryLinksEvents(href, name);
    }
}
