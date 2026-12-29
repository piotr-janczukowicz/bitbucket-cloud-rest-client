package io.github.piotr_janczukowicz.bitbucket.cloud.api.mergequeues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireAtLeast;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketListMergeQueuesFilter(
        @Nullable String targetBranch, @Nullable Integer page) {
    public BitbucketListMergeQueuesFilter {
        requireAtLeast(page, 1, "page");
    }

    public static BitbucketListMergeQueuesFilter empty() {
        return BitbucketListMergeQueuesFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("target_branch", targetBranch)
                .value("page", page)
                .build();
    }
}
