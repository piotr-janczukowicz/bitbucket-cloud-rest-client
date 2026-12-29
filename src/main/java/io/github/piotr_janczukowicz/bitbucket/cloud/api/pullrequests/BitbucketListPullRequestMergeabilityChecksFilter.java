package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketListPullRequestMergeabilityChecksFilter(
        @Nullable String q) {
    public static BitbucketListPullRequestMergeabilityChecksFilter empty() {
        return BitbucketListPullRequestMergeabilityChecksFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("q", q).build();
    }
}
