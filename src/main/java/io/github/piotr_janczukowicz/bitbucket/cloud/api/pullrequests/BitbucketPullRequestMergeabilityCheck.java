package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({
    @JsonSubTypes.Type(value = BitbucketPullRequestStateCheck.class, name = "pullrequest_state_check"),
    @JsonSubTypes.Type(value = BitbucketCurrentUserPermissionCheck.class, name = "current_user_permission_check"),
    @JsonSubTypes.Type(value = BitbucketGitMergeabilityCheck.class, name = "git_mergeability_check"),
    @JsonSubTypes.Type(value = BitbucketStandardMergeCheck.class, name = "standard_merge_check"),
    @JsonSubTypes.Type(value = BitbucketCustomPreMergeCheck.class, name = "custom_pre_merge_check"),
    @JsonSubTypes.Type(value = BitbucketCustomOnMergeCheck.class, name = "custom_on_merge_check"),
    @JsonSubTypes.Type(value = BitbucketMergeQueueCheck.class, name = "merge_queue_check")
})
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = BitbucketPullRequestMergeabilityCheckUnknown.class)
public sealed interface BitbucketPullRequestMergeabilityCheck
        permits BitbucketPullRequestStateCheck,
                BitbucketCurrentUserPermissionCheck,
                BitbucketGitMergeabilityCheck,
                BitbucketStandardMergeCheck,
                BitbucketCustomPreMergeCheck,
                BitbucketCustomOnMergeCheck,
                BitbucketMergeQueueCheck,
                BitbucketPullRequestMergeabilityCheckUnknown {}
