package io.github.piotr_janczukowicz.bitbucket.cloud.api.source;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketCreateCommitByUploadingFileFilterBuilder {

    private String message;
    private String author;
    private String parents;
    private String files;
    private String branch;

    private BitbucketCreateCommitByUploadingFileFilterBuilder() {}

    public static BitbucketCreateCommitByUploadingFileFilterBuilder builder() {
        return new BitbucketCreateCommitByUploadingFileFilterBuilder();
    }

    public static BitbucketCreateCommitByUploadingFileFilterBuilder builder(final BitbucketCreateCommitByUploadingFileFilter from) {
        return new BitbucketCreateCommitByUploadingFileFilterBuilder()
                .message(from.message())
                .author(from.author())
                .parents(from.parents())
                .files(from.files())
                .branch(from.branch());
    }

    public BitbucketCreateCommitByUploadingFileFilterBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public BitbucketCreateCommitByUploadingFileFilterBuilder author(final String author) {
        this.author = author;
        return this;
    }

    public BitbucketCreateCommitByUploadingFileFilterBuilder parents(final String parents) {
        this.parents = parents;
        return this;
    }

    public BitbucketCreateCommitByUploadingFileFilterBuilder files(final String files) {
        this.files = files;
        return this;
    }

    public BitbucketCreateCommitByUploadingFileFilterBuilder branch(final String branch) {
        this.branch = branch;
        return this;
    }

    public BitbucketCreateCommitByUploadingFileFilter build() {
        return new BitbucketCreateCommitByUploadingFileFilter(message, author, parents, files, branch);
    }
}
