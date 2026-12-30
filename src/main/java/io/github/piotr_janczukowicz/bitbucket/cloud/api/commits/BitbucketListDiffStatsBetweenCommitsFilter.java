package io.github.piotr_janczukowicz.bitbucket.cloud.api.commits;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketListDiffStatsBetweenCommitsFilter(
        @Nullable Boolean ignoreWhitespace,
        @Deprecated @Nullable Boolean merge,
        @Nullable List<String> path,
        @Nullable Boolean renames,
        @Nullable Boolean topic) {
    public BitbucketListDiffStatsBetweenCommitsFilter {
        path = ListUtils.copy(path);
    }

    public static BitbucketListDiffStatsBetweenCommitsFilter empty() {
        return BitbucketListDiffStatsBetweenCommitsFilterBuilder.builder().build();
    }

    public Map<String, List<String>> toQueryValues() {
        return QueryParameters.builder()
                .value("ignore_whitespace", ignoreWhitespace)
                .value("merge", merge)
                .repeated("path", path)
                .value("renames", renames)
                .value("topic", topic)
                .buildValues();
    }
}
