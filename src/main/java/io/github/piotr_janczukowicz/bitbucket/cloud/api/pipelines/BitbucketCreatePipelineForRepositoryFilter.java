package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCreatePipelineForRepositoryFilter(
        @Nullable Boolean mergeDefaults, @Nullable String targetBranchToCreate) {
    public static BitbucketCreatePipelineForRepositoryFilter empty() {
        return BitbucketCreatePipelineForRepositoryFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("merge_defaults", mergeDefaults)
                .text("target_branch_to_create", targetBranchToCreate)
                .build();
    }
}
