package io.github.piotr_janczukowicz.bitbucket.cloud.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireAtLeast;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireUniqueItems;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketPaginatedProjectGroupPermissions(
        @Nullable Integer size,
        @Nullable Integer page,
        @Nullable Integer pagelen,
        @Nullable String next,
        @Nullable String previous,
        @Nullable List<BitbucketProjectGroupPermission> values) {
    public BitbucketPaginatedProjectGroupPermissions {
        requireAtLeast(size, 0, "size");
        requireAtLeast(page, 1, "page");
        requireAtLeast(pagelen, 1, "pagelen");
        requireUniqueItems(values, "values");
    }
}
