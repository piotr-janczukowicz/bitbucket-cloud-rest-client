package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketComment;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommentResolution;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequest;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequestCommentContent;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequestCommentInline;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketPullRequestCommentLinks;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketUpdatePullRequestCommentPayloadBuilder {

    private String type;
    private Long id;
    private Instant createdOn;
    private Instant updatedOn;
    private BitbucketPullRequestCommentContent content;
    private BitbucketAccount user;
    private Boolean deleted;
    private BitbucketComment parent;
    private BitbucketPullRequestCommentInline inline;
    private BitbucketPullRequestCommentLinks links;
    private BitbucketPullRequest pullrequest;
    private BitbucketCommentResolution resolution;
    private Boolean pending;
    private Map<String, Object> additionalProperties;

    private BitbucketUpdatePullRequestCommentPayloadBuilder() {}

    public static BitbucketUpdatePullRequestCommentPayloadBuilder builder() {
        return new BitbucketUpdatePullRequestCommentPayloadBuilder();
    }

    public static BitbucketUpdatePullRequestCommentPayloadBuilder builder(final BitbucketUpdatePullRequestCommentPayload from) {
        return new BitbucketUpdatePullRequestCommentPayloadBuilder()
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
                .pullrequest(from.pullrequest())
                .resolution(from.resolution())
                .pending(from.pending())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketUpdatePullRequestCommentPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketUpdatePullRequestCommentPayloadBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public BitbucketUpdatePullRequestCommentPayloadBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketUpdatePullRequestCommentPayloadBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketUpdatePullRequestCommentPayloadBuilder content(final BitbucketPullRequestCommentContent content) {
        this.content = content;
        return this;
    }

    public BitbucketUpdatePullRequestCommentPayloadBuilder user(final BitbucketAccount user) {
        this.user = user;
        return this;
    }

    public BitbucketUpdatePullRequestCommentPayloadBuilder deleted(final Boolean deleted) {
        this.deleted = deleted;
        return this;
    }

    public BitbucketUpdatePullRequestCommentPayloadBuilder parent(final BitbucketComment parent) {
        this.parent = parent;
        return this;
    }

    public BitbucketUpdatePullRequestCommentPayloadBuilder inline(final BitbucketPullRequestCommentInline inline) {
        this.inline = inline;
        return this;
    }

    public BitbucketUpdatePullRequestCommentPayloadBuilder links(final BitbucketPullRequestCommentLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketUpdatePullRequestCommentPayloadBuilder pullrequest(final BitbucketPullRequest pullrequest) {
        this.pullrequest = pullrequest;
        return this;
    }

    public BitbucketUpdatePullRequestCommentPayloadBuilder resolution(final BitbucketCommentResolution resolution) {
        this.resolution = resolution;
        return this;
    }

    public BitbucketUpdatePullRequestCommentPayloadBuilder pending(final Boolean pending) {
        this.pending = pending;
        return this;
    }

    public BitbucketUpdatePullRequestCommentPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketUpdatePullRequestCommentPayload build() {
        return new BitbucketUpdatePullRequestCommentPayload(type, id, createdOn, updatedOn, content, user, deleted, parent, inline, links, pullrequest, resolution, pending, additionalProperties);
    }
}
