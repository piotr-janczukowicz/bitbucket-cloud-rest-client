package io.github.piotr_janczukowicz.bitbucket.cloud.api.snippets;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketListSnippetsInWorkspaceFilter(
        @Nullable BitbucketListSnippetsInWorkspaceRole role) {
    public static BitbucketListSnippetsInWorkspaceFilter empty() {
        return BitbucketListSnippetsInWorkspaceFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("role", role, BitbucketListSnippetsInWorkspaceRole::value)
                .build();
    }
}
