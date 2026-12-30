package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketSearchCodeQuery(
        @Nullable String searchTerm, @Nullable Map<String, Object> filters) {
    public BitbucketSearchCodeQuery {
        filters = MapUtils.deepCopy(filters);
    }
}
