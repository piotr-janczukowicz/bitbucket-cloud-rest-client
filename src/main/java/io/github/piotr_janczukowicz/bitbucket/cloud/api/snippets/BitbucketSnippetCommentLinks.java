package io.github.piotr_janczukowicz.bitbucket.cloud.api.snippets;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketSnippetCommentLinks(
        @Nullable BitbucketSnippetCommentLinksSelf self,
        @Nullable BitbucketSnippetCommentLinksHtml html) {}
