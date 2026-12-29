package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketListActivityLogForPullRequestResponseBuilder {

    private Integer pagelen;
    private String next;
    private List<BitbucketPullRequestActivity> values;

    private BitbucketListActivityLogForPullRequestResponseBuilder() {}

    public static BitbucketListActivityLogForPullRequestResponseBuilder builder() {
        return new BitbucketListActivityLogForPullRequestResponseBuilder();
    }

    public static BitbucketListActivityLogForPullRequestResponseBuilder builder(final BitbucketListActivityLogForPullRequestResponse from) {
        return new BitbucketListActivityLogForPullRequestResponseBuilder()
                .pagelen(from.pagelen())
                .next(from.next())
                .values(from.values());
    }

    public BitbucketListActivityLogForPullRequestResponseBuilder pagelen(final Integer pagelen) {
        this.pagelen = pagelen;
        return this;
    }

    public BitbucketListActivityLogForPullRequestResponseBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public BitbucketListActivityLogForPullRequestResponseBuilder values(final List<BitbucketPullRequestActivity> values) {
        this.values = values;
        return this;
    }

    public BitbucketListActivityLogForPullRequestResponse build() {
        return new BitbucketListActivityLogForPullRequestResponse(pagelen, next, values);
    }
}
