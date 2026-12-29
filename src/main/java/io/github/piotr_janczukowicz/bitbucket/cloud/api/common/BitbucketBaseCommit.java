package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({
    @JsonSubTypes.Type(value = BitbucketCommit.class, name = "commit"),
    @JsonSubTypes.Type(value = BitbucketSnippetCommit.class, name = "snippet_commit")
})
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = BitbucketBaseCommitUnknown.class)
public sealed interface BitbucketBaseCommit
        permits BitbucketCommit, BitbucketSnippetCommit, BitbucketBaseCommitUnknown {}
