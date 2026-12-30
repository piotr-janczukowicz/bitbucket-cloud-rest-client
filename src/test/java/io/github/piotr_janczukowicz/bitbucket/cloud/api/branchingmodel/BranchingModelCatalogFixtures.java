package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;
import java.util.Map;

public final class BranchingModelCatalogFixtures {

    private BranchingModelCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static BitbucketBranchingModel branchingModel() {
        return BitbucketBranchingModelBuilder.builder()
                .type("type")
                .branchTypes(List.of(branchingModelBranchType()))
                .development(branchingModelDevelopment())
                .production(branchingModelProduction())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketBranchingModelBranchType branchingModelBranchType() {
        return BitbucketBranchingModelBranchTypeBuilder.builder()
                .kind(BitbucketBranchingModelBranchTypeKind.FEATURE)
                .prefix("prefix")
                .build();
    }

    public static BitbucketBranchingModelDevelopment branchingModelDevelopment() {
        return BitbucketBranchingModelDevelopmentBuilder.builder()
                .branch(CommonCatalogFixtures.branch())
                .name("name")
                .useMainbranch(true)
                .build();
    }

    public static BitbucketBranchingModelProduction branchingModelProduction() {
        return BitbucketBranchingModelProductionBuilder.builder()
                .branch(CommonCatalogFixtures.branch())
                .name("name")
                .useMainbranch(true)
                .build();
    }

    public static BitbucketBranchingModelSettings branchingModelSettings() {
        return BitbucketBranchingModelSettingsBuilder.builder()
                .type("type")
                .links(branchingModelSettingsLinks())
                .branchTypes(List.of(branchingModelSettingsBranchType()))
                .development(branchingModelSettingsDevelopment())
                .production(branchingModelSettingsProduction())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketBranchingModelSettingsBranchType branchingModelSettingsBranchType() {
        return BitbucketBranchingModelSettingsBranchTypeBuilder.builder()
                .enabled(true)
                .kind(BitbucketBranchingModelSettingsBranchTypeKind.FEATURE)
                .prefix("prefix")
                .build();
    }

    public static BitbucketBranchingModelSettingsDevelopment branchingModelSettingsDevelopment() {
        return BitbucketBranchingModelSettingsDevelopmentBuilder.builder()
                .isValid(true)
                .name(OptionalNull.of("name"))
                .useMainbranch(true)
                .build();
    }

    public static BitbucketBranchingModelSettingsLinks branchingModelSettingsLinks() {
        return BitbucketBranchingModelSettingsLinksBuilder.builder()
                .self(branchingModelSettingsLinksSelf())
                .build();
    }

    public static BitbucketBranchingModelSettingsLinksSelf branchingModelSettingsLinksSelf() {
        return BitbucketBranchingModelSettingsLinksSelfBuilder.builder()
                .href("href")
                .name("name")
                .build();
    }

    public static BitbucketBranchingModelSettingsProduction branchingModelSettingsProduction() {
        return BitbucketBranchingModelSettingsProductionBuilder.builder()
                .isValid(true)
                .name(OptionalNull.of("name"))
                .useMainbranch(true)
                .enabled(true)
                .build();
    }

    public static BitbucketEffectiveRepoBranchingModel effectiveRepoBranchingModel() {
        return BitbucketEffectiveRepoBranchingModelBuilder.builder()
                .type("type")
                .branchTypes(List.of(effectiveRepoBranchingModelBranchType()))
                .development(effectiveRepoBranchingModelDevelopment())
                .production(effectiveRepoBranchingModelProduction())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketEffectiveRepoBranchingModelBranchType effectiveRepoBranchingModelBranchType() {
        return BitbucketEffectiveRepoBranchingModelBranchTypeBuilder.builder()
                .kind(BitbucketEffectiveRepoBranchingModelBranchTypeKind.FEATURE)
                .prefix("prefix")
                .build();
    }

    public static BitbucketEffectiveRepoBranchingModelDevelopment effectiveRepoBranchingModelDevelopment() {
        return BitbucketEffectiveRepoBranchingModelDevelopmentBuilder.builder()
                .branch(CommonCatalogFixtures.branch())
                .name("name")
                .useMainbranch(true)
                .build();
    }

    public static BitbucketEffectiveRepoBranchingModelProduction effectiveRepoBranchingModelProduction() {
        return BitbucketEffectiveRepoBranchingModelProductionBuilder.builder()
                .branch(CommonCatalogFixtures.branch())
                .name("name")
                .useMainbranch(true)
                .build();
    }

    public static BitbucketProjectBranchingModel projectBranchingModel() {
        return BitbucketProjectBranchingModelBuilder.builder()
                .type("type")
                .branchTypes(List.of(projectBranchingModelBranchType()))
                .development(projectBranchingModelDevelopment())
                .production(projectBranchingModelProduction())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketProjectBranchingModelBranchType projectBranchingModelBranchType() {
        return BitbucketProjectBranchingModelBranchTypeBuilder.builder()
                .kind(BitbucketProjectBranchingModelBranchTypeKind.FEATURE)
                .prefix("prefix")
                .build();
    }

    public static BitbucketProjectBranchingModelDevelopment projectBranchingModelDevelopment() {
        return BitbucketProjectBranchingModelDevelopmentBuilder.builder()
                .name("name")
                .useMainbranch(true)
                .build();
    }

    public static BitbucketProjectBranchingModelProduction projectBranchingModelProduction() {
        return BitbucketProjectBranchingModelProductionBuilder.builder()
                .name("name")
                .useMainbranch(true)
                .build();
    }

    public static BitbucketUpdateBranchingModelConfigForProjectPayload updateBranchingModelConfigForProjectPayload() {
        return BitbucketUpdateBranchingModelConfigForProjectPayloadBuilder.builder()
                .type("type")
                .links(branchingModelSettingsLinks())
                .branchTypes(List.of(branchingModelSettingsBranchType()))
                .development(branchingModelSettingsDevelopment())
                .production(branchingModelSettingsProduction())
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketUpdateBranchingModelConfigForRepositoryPayload
            updateBranchingModelConfigForRepositoryPayload() {
        return BitbucketUpdateBranchingModelConfigForRepositoryPayloadBuilder.builder()
                .type("type")
                .links(branchingModelSettingsLinks())
                .branchTypes(List.of(branchingModelSettingsBranchType()))
                .development(branchingModelSettingsDevelopment())
                .production(branchingModelSettingsProduction())
                .additionalProperties(Map.of())
                .build();
    }
}
