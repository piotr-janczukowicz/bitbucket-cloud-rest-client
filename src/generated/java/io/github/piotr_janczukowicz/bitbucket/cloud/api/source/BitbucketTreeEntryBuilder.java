package io.github.piotr_janczukowicz.bitbucket.cloud.api.source;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommit;
import java.util.Map;

@Generated
public final class BitbucketTreeEntryBuilder {

    private String type;
    private String path;
    private BitbucketCommit commit;
    private Map<String, Object> additionalProperties;

    private BitbucketTreeEntryBuilder() {}

    public static BitbucketTreeEntryBuilder builder() {
        return new BitbucketTreeEntryBuilder();
    }

    public static BitbucketTreeEntryBuilder builder(final BitbucketTreeEntry from) {
        return new BitbucketTreeEntryBuilder()
                .type(from.type())
                .path(from.path())
                .commit(from.commit())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketTreeEntryBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketTreeEntryBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public BitbucketTreeEntryBuilder commit(final BitbucketCommit commit) {
        this.commit = commit;
        return this;
    }

    public BitbucketTreeEntryBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketTreeEntry build() {
        return new BitbucketTreeEntry(type, path, commit, additionalProperties);
    }
}
