package io.github.piotr_janczukowicz.bitbucket.cloud.api.refs;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketCreateBranchPayload(String name, BitbucketCreateBranchTarget target) {
    public BitbucketCreateBranchPayload {
        requireNonNull(name, "name");
        requireNonNull(target, "target");
    }
}
