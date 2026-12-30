package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketSearchCodeResponseMatchedFileMatchedChunkLineRangeBuilder {

    private Integer start;
    private Integer end;

    private BitbucketSearchCodeResponseMatchedFileMatchedChunkLineRangeBuilder() {}

    public static BitbucketSearchCodeResponseMatchedFileMatchedChunkLineRangeBuilder builder() {
        return new BitbucketSearchCodeResponseMatchedFileMatchedChunkLineRangeBuilder();
    }

    public static BitbucketSearchCodeResponseMatchedFileMatchedChunkLineRangeBuilder builder(final BitbucketSearchCodeResponseMatchedFileMatchedChunkLineRange from) {
        return new BitbucketSearchCodeResponseMatchedFileMatchedChunkLineRangeBuilder()
                .start(from.start())
                .end(from.end());
    }

    public BitbucketSearchCodeResponseMatchedFileMatchedChunkLineRangeBuilder start(final Integer start) {
        this.start = start;
        return this;
    }

    public BitbucketSearchCodeResponseMatchedFileMatchedChunkLineRangeBuilder end(final Integer end) {
        this.end = end;
        return this;
    }

    public BitbucketSearchCodeResponseMatchedFileMatchedChunkLineRange build() {
        return new BitbucketSearchCodeResponseMatchedFileMatchedChunkLineRange(start, end);
    }
}
