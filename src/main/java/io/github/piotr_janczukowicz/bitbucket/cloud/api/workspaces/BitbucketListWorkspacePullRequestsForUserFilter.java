package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketListWorkspacePullRequestsForUserFilter(
        @Nullable List<BitbucketListWorkspacePullRequestsForUserState> state,
        @Nullable String q,
        @Nullable String sort) {
    public BitbucketListWorkspacePullRequestsForUserFilter {
        state = ListUtils.copy(state);
    }

    public static BitbucketListWorkspacePullRequestsForUserFilter empty() {
        return BitbucketListWorkspacePullRequestsForUserFilterBuilder.builder().build();
    }

    public Map<String, List<String>> toQueryValues() {
        return QueryParameters.builder()
                .repeated("state", state, BitbucketListWorkspacePullRequestsForUserState::value)
                .text("q", q)
                .text("sort", sort)
                .buildValues();
    }
}
