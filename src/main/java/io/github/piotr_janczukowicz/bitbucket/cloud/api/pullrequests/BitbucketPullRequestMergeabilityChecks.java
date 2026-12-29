package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireAtLeast;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketPullRequestMergeabilityChecks(
        @Nullable Long size, List<BitbucketPullRequestMergeabilityCheck> values) {
    public BitbucketPullRequestMergeabilityChecks {
        requireAtLeast(size, 0L, "size");
        requireNonNull(values, "values");
    }
}
