package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireUniqueItems;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketEffectiveRepoBranchingModel(
        @Nullable String type,
        @Nullable List<BitbucketEffectiveRepoBranchingModelBranchType> branchTypes,
        @Nullable BitbucketEffectiveRepoBranchingModelDevelopment development,
        @Nullable BitbucketEffectiveRepoBranchingModelProduction production,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    public BitbucketEffectiveRepoBranchingModel {
        requireUniqueItems(requireSizeAtMost(branchTypes, 4, "branchTypes"), "branchTypes");
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
