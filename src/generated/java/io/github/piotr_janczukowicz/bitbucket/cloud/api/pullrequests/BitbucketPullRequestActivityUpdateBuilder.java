package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequestEndpoint;
import java.time.Instant;

@Generated
public final class BitbucketPullRequestActivityUpdateBuilder {

    private String description;
    private String title;
    private BitbucketPullRequestEndpoint destination;
    private BitbucketPullRequestEndpoint source;
    private String reason;
    private BitbucketPullRequestActivityUpdateState state;
    private BitbucketAccount author;
    private Instant date;

    private BitbucketPullRequestActivityUpdateBuilder() {}

    public static BitbucketPullRequestActivityUpdateBuilder builder() {
        return new BitbucketPullRequestActivityUpdateBuilder();
    }

    public static BitbucketPullRequestActivityUpdateBuilder builder(final BitbucketPullRequestActivityUpdate from) {
        return new BitbucketPullRequestActivityUpdateBuilder()
                .description(from.description())
                .title(from.title())
                .destination(from.destination())
                .source(from.source())
                .reason(from.reason())
                .state(from.state())
                .author(from.author())
                .date(from.date());
    }

    public BitbucketPullRequestActivityUpdateBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public BitbucketPullRequestActivityUpdateBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public BitbucketPullRequestActivityUpdateBuilder destination(final BitbucketPullRequestEndpoint destination) {
        this.destination = destination;
        return this;
    }

    public BitbucketPullRequestActivityUpdateBuilder source(final BitbucketPullRequestEndpoint source) {
        this.source = source;
        return this;
    }

    public BitbucketPullRequestActivityUpdateBuilder reason(final String reason) {
        this.reason = reason;
        return this;
    }

    public BitbucketPullRequestActivityUpdateBuilder state(final BitbucketPullRequestActivityUpdateState state) {
        this.state = state;
        return this;
    }

    public BitbucketPullRequestActivityUpdateBuilder author(final BitbucketAccount author) {
        this.author = author;
        return this;
    }

    public BitbucketPullRequestActivityUpdateBuilder date(final Instant date) {
        this.date = date;
        return this;
    }

    public BitbucketPullRequestActivityUpdate build() {
        return new BitbucketPullRequestActivityUpdate(description, title, destination, source, reason, state, author, date);
    }
}
