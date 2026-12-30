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
public record BitbucketBranchingModel(
        @Nullable String type,
        @Nullable List<BitbucketBranchingModelBranchType> branchTypes,
        @Nullable BitbucketBranchingModelDevelopment development,
        @Nullable BitbucketBranchingModelProduction production,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    public BitbucketBranchingModel {
        requireUniqueItems(requireSizeAtMost(branchTypes, 4, "branchTypes"), "branchTypes");
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
