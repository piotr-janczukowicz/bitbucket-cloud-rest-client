package io.github.piotr_janczukowicz.bitbucket.cloud.api.webhooks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketSubjectTypesWorkspaceLinksEventsBuilder {

    private String href;
    private String name;

    private BitbucketSubjectTypesWorkspaceLinksEventsBuilder() {}

    public static BitbucketSubjectTypesWorkspaceLinksEventsBuilder builder() {
        return new BitbucketSubjectTypesWorkspaceLinksEventsBuilder();
    }

    public static BitbucketSubjectTypesWorkspaceLinksEventsBuilder builder(final BitbucketSubjectTypesWorkspaceLinksEvents from) {
        return new BitbucketSubjectTypesWorkspaceLinksEventsBuilder()
                .href(from.href())
                .name(from.name());
    }

    public BitbucketSubjectTypesWorkspaceLinksEventsBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public BitbucketSubjectTypesWorkspaceLinksEventsBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketSubjectTypesWorkspaceLinksEvents build() {
        return new BitbucketSubjectTypesWorkspaceLinksEvents(href, name);
    }
}
