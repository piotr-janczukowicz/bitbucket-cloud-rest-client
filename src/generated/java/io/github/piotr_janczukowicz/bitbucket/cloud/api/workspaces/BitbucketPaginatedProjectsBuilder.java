package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketProject;
import java.util.List;

@Generated
public final class BitbucketPaginatedProjectsBuilder {

    private Integer size;
    private Integer page;
    private Integer pagelen;
    private String next;
    private String previous;
    private List<BitbucketProject> values;

    private BitbucketPaginatedProjectsBuilder() {}

    public static BitbucketPaginatedProjectsBuilder builder() {
        return new BitbucketPaginatedProjectsBuilder();
    }

    public static BitbucketPaginatedProjectsBuilder builder(final BitbucketPaginatedProjects from) {
        return new BitbucketPaginatedProjectsBuilder()
                .size(from.size())
                .page(from.page())
                .pagelen(from.pagelen())
                .next(from.next())
                .previous(from.previous())
                .values(from.values());
    }

    public BitbucketPaginatedProjectsBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public BitbucketPaginatedProjectsBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public BitbucketPaginatedProjectsBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketPaginatedProjectsBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketPaginatedProjectsBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public BitbucketPaginatedProjectsBuilder values(final List<BitbucketProject> values) {
        this.values = values;
        return this;
    }

    public BitbucketPaginatedProjects build() {
        return new BitbucketPaginatedProjects(size, page, pagelen, next, previous, values);
    }
}
