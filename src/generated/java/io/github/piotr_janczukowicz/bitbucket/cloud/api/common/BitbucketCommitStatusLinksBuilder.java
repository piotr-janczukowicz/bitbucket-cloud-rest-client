package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCommitStatusLinksBuilder {

    private BitbucketCommitStatusLinksSelf self;
    private BitbucketCommitStatusLinksCommit commit;

    private BitbucketCommitStatusLinksBuilder() {}

    public static BitbucketCommitStatusLinksBuilder builder() {
        return new BitbucketCommitStatusLinksBuilder();
    }

    public static BitbucketCommitStatusLinksBuilder builder(final BitbucketCommitStatusLinks from) {
        return new BitbucketCommitStatusLinksBuilder()
                .self(from.self())
                .commit(from.commit());
    }

    public BitbucketCommitStatusLinksBuilder self(final BitbucketCommitStatusLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketCommitStatusLinksBuilder commit(final BitbucketCommitStatusLinksCommit commit) {
        this.commit = commit;
        return this;
    }

    public BitbucketCommitStatusLinks build() {
        return new BitbucketCommitStatusLinks(self, commit);
    }
}
