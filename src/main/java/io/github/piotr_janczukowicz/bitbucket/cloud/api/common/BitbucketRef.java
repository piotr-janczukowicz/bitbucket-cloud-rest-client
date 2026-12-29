package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({
    @JsonSubTypes.Type(value = BitbucketBranch.class, name = "branch"),
    @JsonSubTypes.Type(value = BitbucketTag.class, name = "tag")
})
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = BitbucketRefUnknown.class)
public sealed interface BitbucketRef permits BitbucketBranch, BitbucketTag, BitbucketRefUnknown {}
