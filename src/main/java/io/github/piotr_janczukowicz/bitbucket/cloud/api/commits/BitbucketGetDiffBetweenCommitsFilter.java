package io.github.piotr_janczukowicz.bitbucket.cloud.api.commits;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketGetDiffBetweenCommitsFilter(
        @Nullable Integer context,
        @Nullable List<String> path,
        @Nullable Boolean ignoreWhitespace,
        @Nullable Boolean binary,
        @Nullable Boolean renames,
        @Deprecated @Nullable Boolean merge,
        @Nullable Boolean topic) {
    public BitbucketGetDiffBetweenCommitsFilter {
        path = ListUtils.copy(path);
    }

    public static BitbucketGetDiffBetweenCommitsFilter empty() {
        return BitbucketGetDiffBetweenCommitsFilterBuilder.builder().build();
    }

    public Map<String, List<String>> toQueryValues() {
        return QueryParameters.builder()
                .value("context", context)
                .repeated("path", path)
                .value("ignore_whitespace", ignoreWhitespace)
                .value("binary", binary)
                .value("renames", renames)
                .value("merge", merge)
                .value("topic", topic)
                .buildValues();
    }
}
