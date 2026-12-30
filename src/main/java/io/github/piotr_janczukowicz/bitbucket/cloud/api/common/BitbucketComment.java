package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({
    @JsonSubTypes.Type(value = BitbucketSnippetComment.class, name = "snippet_comment"),
    @JsonSubTypes.Type(value = BitbucketPullRequestComment.class, name = "pullrequest_comment"),
    @JsonSubTypes.Type(value = BitbucketCommitComment.class, name = "commit_comment")
})
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = BitbucketCommentUnknown.class)
public sealed interface BitbucketComment
        permits BitbucketSnippetComment, BitbucketPullRequestComment, BitbucketCommitComment, BitbucketCommentUnknown {}
