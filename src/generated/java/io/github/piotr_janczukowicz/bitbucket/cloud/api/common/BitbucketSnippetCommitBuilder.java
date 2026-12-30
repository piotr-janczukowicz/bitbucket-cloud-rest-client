package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class BitbucketSnippetCommitBuilder {

    private String type;
    private String hash;
    private Instant date;
    private BitbucketAuthor author;
    private BitbucketCommitter committer;
    private String message;
    private BitbucketSnippetCommitSummary summary;
    private List<BitbucketBaseCommit> parents;
    private BitbucketSnippetCommitLinks links;
    private BitbucketSnippet snippet;
    private Map<String, Object> additionalProperties;

    private BitbucketSnippetCommitBuilder() {}

    public static BitbucketSnippetCommitBuilder builder() {
        return new BitbucketSnippetCommitBuilder();
    }

    public static BitbucketSnippetCommitBuilder builder(final BitbucketSnippetCommit from) {
        return new BitbucketSnippetCommitBuilder()
                .type(from.type())
                .hash(from.hash())
                .date(from.date())
                .author(from.author())
                .committer(from.committer())
                .message(from.message())
                .summary(from.summary())
                .parents(from.parents())
                .links(from.links())
                .snippet(from.snippet())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketSnippetCommitBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketSnippetCommitBuilder hash(final String hash) {
        this.hash = hash;
        return this;
    }

    public BitbucketSnippetCommitBuilder date(final Instant date) {
        this.date = date;
        return this;
    }

    public BitbucketSnippetCommitBuilder author(final BitbucketAuthor author) {
        this.author = author;
        return this;
    }

    public BitbucketSnippetCommitBuilder committer(final BitbucketCommitter committer) {
        this.committer = committer;
        return this;
    }

    public BitbucketSnippetCommitBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public BitbucketSnippetCommitBuilder summary(final BitbucketSnippetCommitSummary summary) {
        this.summary = summary;
        return this;
    }

    public BitbucketSnippetCommitBuilder parents(final List<BitbucketBaseCommit> parents) {
        this.parents = parents;
        return this;
    }

    public BitbucketSnippetCommitBuilder links(final BitbucketSnippetCommitLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketSnippetCommitBuilder snippet(final BitbucketSnippet snippet) {
        this.snippet = snippet;
        return this;
    }

    public BitbucketSnippetCommitBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketSnippetCommit build() {
        return new BitbucketSnippetCommit(type, hash, date, author, committer, message, summary, parents, links, snippet, additionalProperties);
    }
}
