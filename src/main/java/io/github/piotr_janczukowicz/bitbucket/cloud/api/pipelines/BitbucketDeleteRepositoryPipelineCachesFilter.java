package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketDeleteRepositoryPipelineCachesFilter(String name) {
    public BitbucketDeleteRepositoryPipelineCachesFilter {
        requireNotBlank(name, "name");
    }

    public static BitbucketDeleteRepositoryPipelineCachesFilter of(final String name) {
        return BitbucketDeleteRepositoryPipelineCachesFilterBuilder.builder()
                .name(name)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("name", name).build();
    }
}
