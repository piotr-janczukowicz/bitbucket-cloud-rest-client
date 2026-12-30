package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({
    @JsonSubTypes.Type(value = BitbucketPipelineTriggerPush.class, name = "pipeline_trigger_push"),
    @JsonSubTypes.Type(value = BitbucketPipelineTriggerManual.class, name = "pipeline_trigger_manual")
})
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = BitbucketPipelineTriggerUnknown.class)
public sealed interface BitbucketPipelineTrigger
        permits BitbucketPipelineTriggerPush, BitbucketPipelineTriggerManual, BitbucketPipelineTriggerUnknown {}
