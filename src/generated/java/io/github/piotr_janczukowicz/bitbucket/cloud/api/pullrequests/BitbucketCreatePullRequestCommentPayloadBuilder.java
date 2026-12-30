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
public final class BitbucketCreatePullRequestCommentPayloadBuilder {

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

    private BitbucketCreatePullRequestCommentPayloadBuilder() {}

    public static BitbucketCreatePullRequestCommentPayloadBuilder builder() {
        return new BitbucketCreatePullRequestCommentPayloadBuilder();
    }

    public static BitbucketCreatePullRequestCommentPayloadBuilder builder(final BitbucketCreatePullRequestCommentPayload from) {
        return new BitbucketCreatePullRequestCommentPayloadBuilder()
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

    public BitbucketCreatePullRequestCommentPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCreatePullRequestCommentPayloadBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public BitbucketCreatePullRequestCommentPayloadBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketCreatePullRequestCommentPayloadBuilder updatedOn(final Instant updatedOn) {
        this.updatedOn = updatedOn;
        return this;
    }

    public BitbucketCreatePullRequestCommentPayloadBuilder content(final BitbucketPullRequestCommentContent content) {
        this.content = content;
        return this;
    }

    public BitbucketCreatePullRequestCommentPayloadBuilder user(final BitbucketAccount user) {
        this.user = user;
        return this;
    }

    public BitbucketCreatePullRequestCommentPayloadBuilder deleted(final Boolean deleted) {
        this.deleted = deleted;
        return this;
    }

    public BitbucketCreatePullRequestCommentPayloadBuilder parent(final BitbucketComment parent) {
        this.parent = parent;
        return this;
    }

    public BitbucketCreatePullRequestCommentPayloadBuilder inline(final BitbucketPullRequestCommentInline inline) {
        this.inline = inline;
        return this;
    }

    public BitbucketCreatePullRequestCommentPayloadBuilder links(final BitbucketPullRequestCommentLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCreatePullRequestCommentPayloadBuilder pullrequest(final BitbucketPullRequest pullrequest) {
        this.pullrequest = pullrequest;
        return this;
    }

    public BitbucketCreatePullRequestCommentPayloadBuilder resolution(final BitbucketCommentResolution resolution) {
        this.resolution = resolution;
        return this;
    }

    public BitbucketCreatePullRequestCommentPayloadBuilder pending(final Boolean pending) {
        this.pending = pending;
        return this;
    }

    public BitbucketCreatePullRequestCommentPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCreatePullRequestCommentPayload build() {
        return new BitbucketCreatePullRequestCommentPayload(type, id, createdOn, updatedOn, content, user, deleted, parent, inline, links, pullrequest, resolution, pending, additionalProperties);
    }
}
