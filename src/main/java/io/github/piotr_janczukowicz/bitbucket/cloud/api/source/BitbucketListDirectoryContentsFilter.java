package io.github.piotr_janczukowicz.bitbucket.cloud.api.source;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketListDirectoryContentsFilter(
        @Nullable String q, @Nullable String sort, @Nullable Integer maxDepth) {
    public static BitbucketListDirectoryContentsFilter empty() {
        return BitbucketListDirectoryContentsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("q", q)
                .text("sort", sort)
                .value("max_depth", maxDepth)
                .build();
    }
}
