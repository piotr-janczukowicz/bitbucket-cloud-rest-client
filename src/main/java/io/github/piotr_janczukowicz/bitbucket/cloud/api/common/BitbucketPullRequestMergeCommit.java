package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMatches;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.BitbucketSchemaPatterns;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketPullRequestMergeCommit(@Nullable String hash) {
    public BitbucketPullRequestMergeCommit {
        requireMatches(hash, BitbucketSchemaPatterns.HASH, "hash");
    }
}
