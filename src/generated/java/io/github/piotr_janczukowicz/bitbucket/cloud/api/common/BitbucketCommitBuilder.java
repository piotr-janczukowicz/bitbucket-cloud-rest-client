package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketCommitBuilder {

    private String type;
    private String hash;
    private Instant date;
    private BitbucketAuthor author;
    private BitbucketCommitter committer;
    private String message;
    private BitbucketCommitSummary summary;
    private List<BitbucketBaseCommit> parents;
    private BitbucketRepository repository;
    private List<BitbucketParticipant> participants;
    private Map<String, Object> additionalProperties;

    private BitbucketCommitBuilder() {}

    public static BitbucketCommitBuilder builder() {
        return new BitbucketCommitBuilder();
    }

    public static BitbucketCommitBuilder builder(final BitbucketCommit from) {
        return new BitbucketCommitBuilder()
                .type(from.type())
                .hash(from.hash())
                .date(from.date())
                .author(from.author())
                .committer(from.committer())
                .message(from.message())
                .summary(from.summary())
                .parents(from.parents())
                .repository(from.repository())
                .participants(from.participants())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCommitBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCommitBuilder hash(final String hash) {
        this.hash = hash;
        return this;
    }

    public BitbucketCommitBuilder date(final Instant date) {
        this.date = date;
        return this;
    }

    public BitbucketCommitBuilder author(final BitbucketAuthor author) {
        this.author = author;
        return this;
    }

    public BitbucketCommitBuilder committer(final BitbucketCommitter committer) {
        this.committer = committer;
        return this;
    }

    public BitbucketCommitBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public BitbucketCommitBuilder summary(final BitbucketCommitSummary summary) {
        this.summary = summary;
        return this;
    }

    public BitbucketCommitBuilder parents(final List<BitbucketBaseCommit> parents) {
        this.parents = parents;
        return this;
    }

    public BitbucketCommitBuilder repository(final BitbucketRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketCommitBuilder participants(final List<BitbucketParticipant> participants) {
        this.participants = participants;
        return this;
    }

    public BitbucketCommitBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCommit build() {
        return new BitbucketCommit(type, hash, date, author, committer, message, summary, parents, repository, participants, additionalProperties);
    }
}
