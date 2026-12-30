package io.github.piotr_janczukowicz.bitbucket.cloud.api.refs;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketListTagsFilter(
        @Nullable String q, @Nullable String sort) {
    public static BitbucketListTagsFilter empty() {
        return BitbucketListTagsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("q", q).text("sort", sort).build();
    }
}
