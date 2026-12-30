package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketListRepositoryPullRequestsFilter(
        @Nullable List<BitbucketListRepositoryPullRequestsState> state,
        @Nullable String q,
        @Nullable String sort) {
    public BitbucketListRepositoryPullRequestsFilter {
        state = ListUtils.copy(state);
    }

    public static BitbucketListRepositoryPullRequestsFilter empty() {
        return BitbucketListRepositoryPullRequestsFilterBuilder.builder().build();
    }

    public Map<String, List<String>> toQueryValues() {
        return QueryParameters.builder()
                .repeated("state", state, BitbucketListRepositoryPullRequestsState::value)
                .text("q", q)
                .text("sort", sort)
                .buildValues();
    }
}
