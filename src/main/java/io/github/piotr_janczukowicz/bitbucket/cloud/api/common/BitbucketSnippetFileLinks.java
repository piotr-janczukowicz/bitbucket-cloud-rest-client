package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketSnippetFileLinks(
        @Nullable BitbucketSnippetFileLinksSelf self,
        @Nullable BitbucketSnippetFileLinksHtml html) {}
