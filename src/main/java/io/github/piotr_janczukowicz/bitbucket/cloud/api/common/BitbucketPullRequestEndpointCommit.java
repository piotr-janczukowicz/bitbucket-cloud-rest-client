package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMatches;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.BitbucketSchemaPatterns;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketPullRequestEndpointCommit(@Nullable String hash) {
    public BitbucketPullRequestEndpointCommit {
        requireMatches(hash, BitbucketSchemaPatterns.HASH, "hash");
    }
}
