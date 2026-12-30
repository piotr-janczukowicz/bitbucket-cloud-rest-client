package io.github.piotr_janczukowicz.bitbucket.cloud.api.commitstatuses;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketListCommitStatusesForCommitFilter(
        @Nullable String refname,
        @Nullable String q,
        @Nullable String sort) {
    public static BitbucketListCommitStatusesForCommitFilter empty() {
        return BitbucketListCommitStatusesForCommitFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("refname", refname)
                .text("q", q)
                .text("sort", sort)
                .build();
    }
}
