package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({
    @JsonSubTypes.Type(value = BitbucketRepository.class, name = "repository"),
    @JsonSubTypes.Type(value = BitbucketWorkspace.class, name = "workspace")
})
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = BitbucketWebhookSubscriptionSubjectUnknown.class)
public sealed interface BitbucketWebhookSubscriptionSubject
        permits BitbucketRepository, BitbucketWorkspace, BitbucketWebhookSubscriptionSubjectUnknown {}
