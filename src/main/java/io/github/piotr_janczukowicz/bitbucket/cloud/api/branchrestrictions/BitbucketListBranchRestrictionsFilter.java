package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchrestrictions;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketListBranchRestrictionsFilter(
        @Nullable String kind, @Nullable String pattern) {
    public static BitbucketListBranchRestrictionsFilter empty() {
        return BitbucketListBranchRestrictionsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("kind", kind)
                .text("pattern", pattern)
                .build();
    }
}
