package io.github.piotr_janczukowicz.bitbucket.cloud.api.mergequeues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireAtLeast;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketListMergeQueuePullRequestsFilter(
        @Nullable Integer page) {
    public BitbucketListMergeQueuePullRequestsFilter {
        requireAtLeast(page, 1, "page");
    }

    public static BitbucketListMergeQueuePullRequestsFilter empty() {
        return BitbucketListMergeQueuePullRequestsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().value("page", page).build();
    }
}
