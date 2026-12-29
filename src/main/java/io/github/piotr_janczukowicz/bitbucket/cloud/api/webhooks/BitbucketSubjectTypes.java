package io.github.piotr_janczukowicz.bitbucket.cloud.api.webhooks;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketSubjectTypes(
        @Nullable BitbucketSubjectTypesRepository repository,
        @Nullable BitbucketSubjectTypesWorkspace workspace) {}
