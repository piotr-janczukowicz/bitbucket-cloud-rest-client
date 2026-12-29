package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum BitbucketWebhookSubscriptionEvent {
    ISSUE_COMMENT_CREATED("issue:comment_created"),
    ISSUE_CREATED("issue:created"),
    ISSUE_UPDATED("issue:updated"),
    PIPELINE_SPAN_CREATED("pipeline:span_created"),
    PROJECT_UPDATED("project:updated"),
    PULLREQUEST_APPROVED("pullrequest:approved"),
    PULLREQUEST_CHANGES_REQUEST_CREATED("pullrequest:changes_request_created"),
    PULLREQUEST_CHANGES_REQUEST_REMOVED("pullrequest:changes_request_removed"),
    PULLREQUEST_COMMENT_CREATED("pullrequest:comment_created"),
    PULLREQUEST_COMMENT_DELETED("pullrequest:comment_deleted"),
    PULLREQUEST_COMMENT_REOPENED("pullrequest:comment_reopened"),
    PULLREQUEST_COMMENT_RESOLVED("pullrequest:comment_resolved"),
    PULLREQUEST_COMMENT_UPDATED("pullrequest:comment_updated"),
    PULLREQUEST_CREATED("pullrequest:created"),
    PULLREQUEST_FULFILLED("pullrequest:fulfilled"),
    PULLREQUEST_PUSH("pullrequest:push"),
    PULLREQUEST_REJECTED("pullrequest:rejected"),
    PULLREQUEST_UNAPPROVED("pullrequest:unapproved"),
    PULLREQUEST_UPDATED("pullrequest:updated"),
    REPO_COMMIT_COMMENT_CREATED("repo:commit_comment_created"),
    REPO_COMMIT_STATUS_CREATED("repo:commit_status_created"),
    REPO_COMMIT_STATUS_UPDATED("repo:commit_status_updated"),
    REPO_CREATED("repo:created"),
    REPO_DELETED("repo:deleted"),
    REPO_FORK("repo:fork"),
    REPO_IMPORTED("repo:imported"),
    REPO_PUSH("repo:push"),
    REPO_TRANSFER("repo:transfer"),
    REPO_UPDATED("repo:updated"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<BitbucketWebhookSubscriptionEvent> VALUE_INDEX =
            EnumUtils.index(BitbucketWebhookSubscriptionEvent.class, BitbucketWebhookSubscriptionEvent::value);

    private final String value;

    BitbucketWebhookSubscriptionEvent(final String value) {
        this.value = value;
    }

    @JsonValue
    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    @JsonCreator
    public static BitbucketWebhookSubscriptionEvent of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
