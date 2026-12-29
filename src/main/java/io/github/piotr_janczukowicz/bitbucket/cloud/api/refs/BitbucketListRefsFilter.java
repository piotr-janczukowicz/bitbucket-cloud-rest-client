package io.github.piotr_janczukowicz.bitbucket.cloud.api.refs;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketListRefsFilter(
        @Nullable String q, @Nullable String sort) {
    public static BitbucketListRefsFilter empty() {
        return BitbucketListRefsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("q", q).text("sort", sort).build();
    }
}
