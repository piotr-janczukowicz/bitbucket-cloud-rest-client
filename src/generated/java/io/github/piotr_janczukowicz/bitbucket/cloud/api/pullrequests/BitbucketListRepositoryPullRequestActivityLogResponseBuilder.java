package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketListRepositoryPullRequestActivityLogResponseBuilder {

    private Integer pagelen;
    private String next;
    private List<BitbucketPullRequestActivity> values;

    private BitbucketListRepositoryPullRequestActivityLogResponseBuilder() {}

    public static BitbucketListRepositoryPullRequestActivityLogResponseBuilder builder() {
        return new BitbucketListRepositoryPullRequestActivityLogResponseBuilder();
    }

    public static BitbucketListRepositoryPullRequestActivityLogResponseBuilder builder(final BitbucketListRepositoryPullRequestActivityLogResponse from) {
        return new BitbucketListRepositoryPullRequestActivityLogResponseBuilder()
                .pagelen(from.pagelen())
                .next(from.next())
                .values(from.values());
    }

    public BitbucketListRepositoryPullRequestActivityLogResponseBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketListRepositoryPullRequestActivityLogResponseBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketListRepositoryPullRequestActivityLogResponseBuilder values(final List<BitbucketPullRequestActivity> values) {
        this.values = values;
        return this;
    }

    public BitbucketListRepositoryPullRequestActivityLogResponse build() {
        return new BitbucketListRepositoryPullRequestActivityLogResponse(pagelen, next, values);
    }
}
