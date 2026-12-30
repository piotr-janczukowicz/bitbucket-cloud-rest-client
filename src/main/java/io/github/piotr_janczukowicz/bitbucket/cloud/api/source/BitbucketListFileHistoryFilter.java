package io.github.piotr_janczukowicz.bitbucket.cloud.api.source;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketListFileHistoryFilter(
        @Nullable String renames,
        @Nullable String q,
        @Nullable String sort) {
    public static BitbucketListFileHistoryFilter empty() {
        return BitbucketListFileHistoryFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("renames", renames)
                .text("q", q)
                .text("sort", sort)
                .build();
    }
}
