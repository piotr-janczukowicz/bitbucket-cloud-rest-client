package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketPipelineImage(
        @Nullable String name,
        @Nullable String username,
        @Nullable String password,
        @Nullable String email) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code password} redacted
     */
    @Override
    public String toString() {
        return "BitbucketPipelineImage[name=" + name + ", username=" + username + ", password=<redacted>, email="
                + email + "]";
    }
}
