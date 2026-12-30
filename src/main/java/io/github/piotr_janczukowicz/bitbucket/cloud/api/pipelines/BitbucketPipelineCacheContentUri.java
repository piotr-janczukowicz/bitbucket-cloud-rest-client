package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketPipelineCacheContentUri(@Nullable String uri) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code uri} redacted
     */
    @Override
    public String toString() {
        return "BitbucketPipelineCacheContentUri[uri=<redacted>]";
    }
}
