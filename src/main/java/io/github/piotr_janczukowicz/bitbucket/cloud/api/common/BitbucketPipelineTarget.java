package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({
    @JsonSubTypes.Type(value = BitbucketPipelineRefTarget.class, name = "pipeline_ref_target"),
    @JsonSubTypes.Type(value = BitbucketPipelineCommitTarget.class, name = "pipeline_commit_target"),
    @JsonSubTypes.Type(value = BitbucketPipelinePullRequestTarget.class, name = "pipeline_pullrequest_target")
})
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = BitbucketPipelineTargetUnknown.class)
public sealed interface BitbucketPipelineTarget
        permits BitbucketPipelineRefTarget,
                BitbucketPipelineCommitTarget,
                BitbucketPipelinePullRequestTarget,
                BitbucketPipelineTargetUnknown {}
