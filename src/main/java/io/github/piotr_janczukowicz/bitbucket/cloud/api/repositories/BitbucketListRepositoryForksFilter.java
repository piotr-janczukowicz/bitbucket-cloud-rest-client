package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketListRepositoryForksFilter(
        @Nullable BitbucketListRepositoryForksRole role,
        @Nullable String q,
        @Nullable String sort) {
    public static BitbucketListRepositoryForksFilter empty() {
        return BitbucketListRepositoryForksFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("role", role, BitbucketListRepositoryForksRole::value)
                .text("q", q)
                .text("sort", sort)
                .build();
    }
}
