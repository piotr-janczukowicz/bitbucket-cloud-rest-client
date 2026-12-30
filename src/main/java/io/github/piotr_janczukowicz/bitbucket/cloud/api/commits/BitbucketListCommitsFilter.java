package io.github.piotr_janczukowicz.bitbucket.cloud.api.commits;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketListCommitsFilter(
        @Nullable List<String> include,
        @Nullable List<String> exclude,
        @Nullable String path) {
    public BitbucketListCommitsFilter {
        include = ListUtils.copy(include);
        exclude = ListUtils.copy(exclude);
    }

    public static BitbucketListCommitsFilter empty() {
        return BitbucketListCommitsFilterBuilder.builder().build();
    }

    public Map<String, List<String>> toQueryValues() {
        return QueryParameters.builder()
                .repeated("include", include)
                .repeated("exclude", exclude)
                .text("path", path)
                .buildValues();
    }
}
