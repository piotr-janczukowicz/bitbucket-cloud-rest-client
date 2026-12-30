package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketListRepositoryPermissionsForWorkspaceFilter(
        @Nullable String q, @Nullable String sort) {
    public static BitbucketListRepositoryPermissionsForWorkspaceFilter empty() {
        return BitbucketListRepositoryPermissionsForWorkspaceFilterBuilder.builder()
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("q", q).text("sort", sort).build();
    }
}
