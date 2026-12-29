package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketGroup;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRepository;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketRepositoryGroupPermission(
        String type,
        @Nullable BitbucketRepositoryGroupPermissionLinks links,
        @Nullable BitbucketRepositoryGroupPermissionLevel permission,
        @Nullable BitbucketGroup group,
        @Nullable BitbucketRepository repository,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    public BitbucketRepositoryGroupPermission {
        requireNonNull(type, "type");
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
