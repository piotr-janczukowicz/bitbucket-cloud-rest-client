package io.github.piotr_janczukowicz.bitbucket.cloud.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketComment;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommit;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommitCommentContent;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommitCommentInline;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommitCommentLinks;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketCreateCommitCommentPayloadBuilder {

    private String type;
    private Long id;
    private Instant createdOn;
    private Instant updatedOn;
    private BitbucketCommitCommentContent content;
    private BitbucketAccount user;
    private Boolean deleted;
    private BitbucketComment parent;
    private BitbucketCommitCommentInline inline;
    private BitbucketCommitCommentLinks links;
    private BitbucketCommit commit;
    private Map<String, Object> additionalProperties;

    private BitbucketCreateCommitCommentPayloadBuilder() {}

    public static BitbucketCreateCommitCommentPayloadBuilder builder() {
        return new BitbucketCreateCommitCommentPayloadBuilder();
    }

    public static BitbucketCreateCommitCommentPayloadBuilder builder(final BitbucketCreateCommitCommentPayload from) {
        return new BitbucketCreateCommitCommentPayloadBuilder()
                .type(from.type())
                .id(from.id())
                .createdOn(from.createdOn())
                .updatedOn(from.updatedOn())
                .content(from.content())
                .user(from.user())
                .deleted(from.deleted())
                .parent(from.parent())
                .inline(from.inline())
                .links(from.links())
                .commit(from.commit())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCreateCommitCommentPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCreateCommitCommentPayloadBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public BitbucketCreateCommitCommentPayloadBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketCreateCommitCommentPayloadBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketCreateCommitCommentPayloadBuilder content(final BitbucketCommitCommentContent content) {
        this.content = content;
        return this;
    }

    public BitbucketCreateCommitCommentPayloadBuilder user(final BitbucketAccount user) {
        this.user = user;
        return this;
    }

    public BitbucketCreateCommitCommentPayloadBuilder deleted(final Boolean deleted) {
        this.deleted = deleted;
        return this;
    }

    public BitbucketCreateCommitCommentPayloadBuilder parent(final BitbucketComment parent) {
        this.parent = parent;
        return this;
    }

    public BitbucketCreateCommitCommentPayloadBuilder inline(final BitbucketCommitCommentInline inline) {
        this.inline = inline;
        return this;
    }

    public BitbucketCreateCommitCommentPayloadBuilder links(final BitbucketCommitCommentLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCreateCommitCommentPayloadBuilder commit(final BitbucketCommit commit) {
        this.commit = commit;
        return this;
    }

    public BitbucketCreateCommitCommentPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCreateCommitCommentPayload build() {
        return new BitbucketCreateCommitCommentPayload(type, id, createdOn, updatedOn, content, user, deleted, parent, inline, links, commit, additionalProperties);
    }
}
