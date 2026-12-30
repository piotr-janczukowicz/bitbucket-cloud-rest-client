package io.github.piotr_janczukowicz.bitbucket.cloud.api.refs;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCreateBranchTarget(String hash) {
    public BitbucketCreateBranchTarget {
        requireNonNull(hash, "hash");
    }
}
