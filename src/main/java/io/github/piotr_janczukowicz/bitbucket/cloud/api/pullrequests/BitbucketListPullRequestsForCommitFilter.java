package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketListPullRequestsForCommitFilter(
        @Nullable Integer page) {
    public static BitbucketListPullRequestsForCommitFilter empty() {
        return BitbucketListPullRequestsForCommitFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().value("page", page).build();
    }
}
