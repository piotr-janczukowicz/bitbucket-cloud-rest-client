package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketSearchCodeResponseMatchedFileMatchedChunkBuilder {

    private String sourceCode;
    private BitbucketSearchCodeResponseMatchedFileMatchedChunkLineRange lineRange;
    private List<Integer> matchedLineNumbers;
    private List<List<Integer>> matchedRanges;

    private BitbucketSearchCodeResponseMatchedFileMatchedChunkBuilder() {}

    public static BitbucketSearchCodeResponseMatchedFileMatchedChunkBuilder builder() {
        return new BitbucketSearchCodeResponseMatchedFileMatchedChunkBuilder();
    }

    public static BitbucketSearchCodeResponseMatchedFileMatchedChunkBuilder builder(final BitbucketSearchCodeResponseMatchedFileMatchedChunk from) {
        return new BitbucketSearchCodeResponseMatchedFileMatchedChunkBuilder()
                .sourceCode(from.sourceCode())
                .lineRange(from.lineRange())
                .matchedLineNumbers(from.matchedLineNumbers())
                .matchedRanges(from.matchedRanges());
    }

    public BitbucketSearchCodeResponseMatchedFileMatchedChunkBuilder sourceCode(final String sourceCode) {
        this.sourceCode = sourceCode;
        return this;
    }

    public BitbucketSearchCodeResponseMatchedFileMatchedChunkBuilder lineRange(final BitbucketSearchCodeResponseMatchedFileMatchedChunkLineRange lineRange) {
        this.lineRange = lineRange;
        return this;
    }

    public BitbucketSearchCodeResponseMatchedFileMatchedChunkBuilder matchedLineNumbers(final List<Integer> matchedLineNumbers) {
        this.matchedLineNumbers = matchedLineNumbers;
        return this;
    }

    public BitbucketSearchCodeResponseMatchedFileMatchedChunkBuilder matchedRanges(final List<List<Integer>> matchedRanges) {
        this.matchedRanges = matchedRanges;
        return this;
    }

    public BitbucketSearchCodeResponseMatchedFileMatchedChunk build() {
        return new BitbucketSearchCodeResponseMatchedFileMatchedChunk(sourceCode, lineRange, matchedLineNumbers, matchedRanges);
    }
}
