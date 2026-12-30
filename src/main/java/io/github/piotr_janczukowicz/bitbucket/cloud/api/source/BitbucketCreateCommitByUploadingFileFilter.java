package io.github.piotr_janczukowicz.bitbucket.cloud.api.source;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCreateCommitByUploadingFileFilter(
        @Nullable String message,
        @Nullable String author,
        @Nullable String parents,
        @Nullable String files,
        @Nullable String branch) {
    public static BitbucketCreateCommitByUploadingFileFilter empty() {
        return BitbucketCreateCommitByUploadingFileFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("message", message)
                .text("author", author)
                .text("parents", parents)
                .text("files", files)
                .text("branch", branch)
                .build();
    }
}
