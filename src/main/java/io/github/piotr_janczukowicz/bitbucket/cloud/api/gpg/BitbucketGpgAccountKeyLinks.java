package io.github.piotr_janczukowicz.bitbucket.cloud.api.gpg;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketGpgAccountKeyLinks(@Nullable BitbucketGpgAccountKeyLinksSelf self) {}
