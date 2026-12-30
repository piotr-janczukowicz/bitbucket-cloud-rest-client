package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketCommitFileBuilder {

    private String type;
    private String path;
    private BitbucketCommit commit;
    private List<BitbucketCommitFileAttribute> attributes;
    private String escapedPath;
    private Map<String, Object> additionalProperties;

    private BitbucketCommitFileBuilder() {}

    public static BitbucketCommitFileBuilder builder() {
        return new BitbucketCommitFileBuilder();
    }

    public static BitbucketCommitFileBuilder builder(final BitbucketCommitFile from) {
        return new BitbucketCommitFileBuilder()
                .type(from.type())
                .path(from.path())
                .commit(from.commit())
                .attributes(from.attributes())
                .escapedPath(from.escapedPath())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCommitFileBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCommitFileBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public BitbucketCommitFileBuilder commit(final BitbucketCommit commit) {
        this.commit = commit;
        return this;
    }

    public BitbucketCommitFileBuilder attributes(final List<BitbucketCommitFileAttribute> attributes) {
        this.attributes = attributes;
        return this;
    }

    public BitbucketCommitFileBuilder escapedPath(final String escapedPath) {
        this.escapedPath = escapedPath;
        return this;
    }

    public BitbucketCommitFileBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCommitFile build() {
        return new BitbucketCommitFile(type, path, commit, attributes, escapedPath, additionalProperties);
    }
}
