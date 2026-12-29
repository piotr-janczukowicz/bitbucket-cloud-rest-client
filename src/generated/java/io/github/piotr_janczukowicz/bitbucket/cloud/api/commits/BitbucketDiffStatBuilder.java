package io.github.piotr_janczukowicz.bitbucket.cloud.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommitFile;
import java.util.Map;

@Generated
public final class BitbucketDiffStatBuilder {

    private String type;
    private BitbucketDiffStatStatus status;
    private Integer linesAdded;
    private Integer linesRemoved;
    private BitbucketCommitFile old;
    private BitbucketCommitFile newValue;
    private Map<String, Object> additionalProperties;

    private BitbucketDiffStatBuilder() {}

    public static BitbucketDiffStatBuilder builder() {
        return new BitbucketDiffStatBuilder();
    }

    public static BitbucketDiffStatBuilder builder(final BitbucketDiffStat from) {
        return new BitbucketDiffStatBuilder()
                .type(from.type())
                .status(from.status())
                .linesAdded(from.linesAdded())
                .linesRemoved(from.linesRemoved())
                .old(from.old())
                .newValue(from.newValue())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketDiffStatBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketDiffStatBuilder status(final BitbucketDiffStatStatus status) {
        this.status = status;
        return this;
    }

    public BitbucketDiffStatBuilder linesAdded(final Integer linesAdded) {
        this.linesAdded = linesAdded;
        return this;
    }

    public BitbucketDiffStatBuilder linesRemoved(final Integer linesRemoved) {
        this.linesRemoved = linesRemoved;
        return this;
    }

    public BitbucketDiffStatBuilder old(final BitbucketCommitFile old) {
        this.old = old;
        return this;
    }

    public BitbucketDiffStatBuilder newValue(final BitbucketCommitFile newValue) {
        this.newValue = newValue;
        return this;
    }

    public BitbucketDiffStatBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketDiffStat build() {
        return new BitbucketDiffStat(type, status, linesAdded, linesRemoved, old, newValue, additionalProperties);
    }
}
