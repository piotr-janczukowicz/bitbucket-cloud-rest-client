package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireUniqueItems;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketUpdateBranchingModelConfigForRepositoryPayload(
        @Nullable String type,
        @Nullable BitbucketBranchingModelSettingsLinks links,
        @Nullable List<BitbucketBranchingModelSettingsBranchType> branchTypes,
        @Nullable BitbucketBranchingModelSettingsDevelopment development,
        @Nullable BitbucketBranchingModelSettingsProduction production,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    private static final Set<String> NAMED_KEYS = Set.of("type", "links", "branch_types", "development", "production");

    public BitbucketUpdateBranchingModelConfigForRepositoryPayload {
        branchTypes =
                ListUtils.copy(requireUniqueItems(requireSizeAtMost(branchTypes, 4, "branchTypes"), "branchTypes"));
        additionalProperties = MapUtils.orEmpty(additionalProperties);
        for (final String key : additionalProperties.keySet()) {
            if (NAMED_KEYS.contains(key)) {
                throw new IllegalArgumentException("additionalProperties must not hold the property " + key);
            }
        }
        additionalProperties = MapUtils.deepCopy(additionalProperties);
    }
}
