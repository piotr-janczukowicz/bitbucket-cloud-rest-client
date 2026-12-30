package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketTagLinks(
        @Nullable BitbucketTagLinksSelf self,
        @Nullable BitbucketTagLinksCommits commits,
        @Nullable BitbucketTagLinksHtml html) {}
