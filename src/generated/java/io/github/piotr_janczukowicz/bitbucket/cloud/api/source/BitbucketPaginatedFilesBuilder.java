package io.github.piotr_janczukowicz.bitbucket.cloud.api.source;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommitFile;
import java.util.List;

@Generated
public final class BitbucketPaginatedFilesBuilder {

    private Integer size;
    private Integer page;
    private Integer pagelen;
    private String next;
    private String previous;
    private List<BitbucketCommitFile> values;

    private BitbucketPaginatedFilesBuilder() {}

    public static BitbucketPaginatedFilesBuilder builder() {
        return new BitbucketPaginatedFilesBuilder();
    }

    public static BitbucketPaginatedFilesBuilder builder(final BitbucketPaginatedFiles from) {
        return new BitbucketPaginatedFilesBuilder()
                .size(from.size())
                .page(from.page())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous())
                .values(from.values());
    }

    public BitbucketPaginatedFilesBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedFilesBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedFilesBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedFilesBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedFilesBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedFilesBuilder values(final List<BitbucketCommitFile> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedFiles build() {
        return new BitbucketPaginatedFiles(size, page, pagelen, next, previous, values);
    }
}
