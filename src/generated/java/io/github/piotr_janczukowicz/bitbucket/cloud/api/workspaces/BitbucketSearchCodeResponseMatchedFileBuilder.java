package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketSearchCodeResponseMatchedFileBuilder {

    private String path;
    private String name;
    private String language;
    private String url;
    private String repositoryId;
    private String version;
    private String branchOrTagName;
    private Boolean isDefaultBranch;
    private List<BitbucketSearchCodeResponseMatchedFileMatchedChunk> matchedChunks;

    private BitbucketSearchCodeResponseMatchedFileBuilder() {}

    public static BitbucketSearchCodeResponseMatchedFileBuilder builder() {
        return new BitbucketSearchCodeResponseMatchedFileBuilder();
    }

    public static BitbucketSearchCodeResponseMatchedFileBuilder builder(final BitbucketSearchCodeResponseMatchedFile from) {
        return new BitbucketSearchCodeResponseMatchedFileBuilder()
                .path(from.path())
                .name(from.name())
                .language(from.language())
                .url(from.url())
                .repositoryId(from.repositoryId())
                .version(from.version())
                .branchOrTagName(from.branchOrTagName())
                .isDefaultBranch(from.isDefaultBranch())
                .matchedChunks(from.matchedChunks());
    }

    public BitbucketSearchCodeResponseMatchedFileBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public BitbucketSearchCodeResponseMatchedFileBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketSearchCodeResponseMatchedFileBuilder language(final String language) {
        this.language = language;
        return this;
    }

    public BitbucketSearchCodeResponseMatchedFileBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public BitbucketSearchCodeResponseMatchedFileBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public BitbucketSearchCodeResponseMatchedFileBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public BitbucketSearchCodeResponseMatchedFileBuilder branchOrTagName(final String branchOrTagName) {
        this.branchOrTagName = branchOrTagName;
        return this;
    }

    public BitbucketSearchCodeResponseMatchedFileBuilder isDefaultBranch(final Boolean isDefaultBranch) {
        this.isDefaultBranch = isDefaultBranch;
        return this;
    }

    public BitbucketSearchCodeResponseMatchedFileBuilder matchedChunks(final List<BitbucketSearchCodeResponseMatchedFileMatchedChunk> matchedChunks) {
        this.matchedChunks = matchedChunks;
        return this;
    }

    public BitbucketSearchCodeResponseMatchedFile build() {
        return new BitbucketSearchCodeResponseMatchedFile(path, name, language, url, repositoryId, version, branchOrTagName, isDefaultBranch, matchedChunks);
    }
}
