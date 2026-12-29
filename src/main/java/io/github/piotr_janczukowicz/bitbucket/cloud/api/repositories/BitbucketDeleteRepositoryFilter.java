package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketDeleteRepositoryFilter(@Nullable String redirectTo) {
    public static BitbucketDeleteRepositoryFilter empty() {
        return BitbucketDeleteRepositoryFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("redirect_to", redirectTo).build();
    }
}
