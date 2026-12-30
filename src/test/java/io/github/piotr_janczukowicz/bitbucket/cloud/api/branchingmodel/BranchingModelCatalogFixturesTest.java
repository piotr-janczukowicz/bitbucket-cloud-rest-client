package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BranchingModelCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenBranchingModelIsCopied() {
        final BitbucketBranchingModel fixture = BranchingModelCatalogFixtures.branchingModel();

        assertThat(BitbucketBranchingModelBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchingModelBranchTypeIsCopied() {
        final BitbucketBranchingModelBranchType fixture = BranchingModelCatalogFixtures.branchingModelBranchType();

        assertThat(BitbucketBranchingModelBranchTypeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchingModelDevelopmentIsCopied() {
        final BitbucketBranchingModelDevelopment fixture = BranchingModelCatalogFixtures.branchingModelDevelopment();

        assertThat(BitbucketBranchingModelDevelopmentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchingModelProductionIsCopied() {
        final BitbucketBranchingModelProduction fixture = BranchingModelCatalogFixtures.branchingModelProduction();

        assertThat(BitbucketBranchingModelProductionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchingModelSettingsIsCopied() {
        final BitbucketBranchingModelSettings fixture = BranchingModelCatalogFixtures.branchingModelSettings();

        assertThat(BitbucketBranchingModelSettingsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchingModelSettingsBranchTypeIsCopied() {
        final BitbucketBranchingModelSettingsBranchType fixture =
                BranchingModelCatalogFixtures.branchingModelSettingsBranchType();

        assertThat(BitbucketBranchingModelSettingsBranchTypeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchingModelSettingsDevelopmentIsCopied() {
        final BitbucketBranchingModelSettingsDevelopment fixture =
                BranchingModelCatalogFixtures.branchingModelSettingsDevelopment();

        assertThat(BitbucketBranchingModelSettingsDevelopmentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchingModelSettingsLinksIsCopied() {
        final BitbucketBranchingModelSettingsLinks fixture =
                BranchingModelCatalogFixtures.branchingModelSettingsLinks();

        assertThat(BitbucketBranchingModelSettingsLinksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchingModelSettingsLinksSelfIsCopied() {
        final BitbucketBranchingModelSettingsLinksSelf fixture =
                BranchingModelCatalogFixtures.branchingModelSettingsLinksSelf();

        assertThat(BitbucketBranchingModelSettingsLinksSelfBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchingModelSettingsProductionIsCopied() {
        final BitbucketBranchingModelSettingsProduction fixture =
                BranchingModelCatalogFixtures.branchingModelSettingsProduction();

        assertThat(BitbucketBranchingModelSettingsProductionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEffectiveRepoBranchingModelIsCopied() {
        final BitbucketEffectiveRepoBranchingModel fixture =
                BranchingModelCatalogFixtures.effectiveRepoBranchingModel();

        assertThat(BitbucketEffectiveRepoBranchingModelBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEffectiveRepoBranchingModelBranchTypeIsCopied() {
        final BitbucketEffectiveRepoBranchingModelBranchType fixture =
                BranchingModelCatalogFixtures.effectiveRepoBranchingModelBranchType();

        assertThat(BitbucketEffectiveRepoBranchingModelBranchTypeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEffectiveRepoBranchingModelDevelopmentIsCopied() {
        final BitbucketEffectiveRepoBranchingModelDevelopment fixture =
                BranchingModelCatalogFixtures.effectiveRepoBranchingModelDevelopment();

        assertThat(BitbucketEffectiveRepoBranchingModelDevelopmentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEffectiveRepoBranchingModelProductionIsCopied() {
        final BitbucketEffectiveRepoBranchingModelProduction fixture =
                BranchingModelCatalogFixtures.effectiveRepoBranchingModelProduction();

        assertThat(BitbucketEffectiveRepoBranchingModelProductionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectBranchingModelIsCopied() {
        final BitbucketProjectBranchingModel fixture = BranchingModelCatalogFixtures.projectBranchingModel();

        assertThat(BitbucketProjectBranchingModelBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectBranchingModelBranchTypeIsCopied() {
        final BitbucketProjectBranchingModelBranchType fixture =
                BranchingModelCatalogFixtures.projectBranchingModelBranchType();

        assertThat(BitbucketProjectBranchingModelBranchTypeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectBranchingModelDevelopmentIsCopied() {
        final BitbucketProjectBranchingModelDevelopment fixture =
                BranchingModelCatalogFixtures.projectBranchingModelDevelopment();

        assertThat(BitbucketProjectBranchingModelDevelopmentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectBranchingModelProductionIsCopied() {
        final BitbucketProjectBranchingModelProduction fixture =
                BranchingModelCatalogFixtures.projectBranchingModelProduction();

        assertThat(BitbucketProjectBranchingModelProductionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateBranchingModelConfigForProjectPayloadIsCopied() {
        final BitbucketUpdateBranchingModelConfigForProjectPayload fixture =
                BranchingModelCatalogFixtures.updateBranchingModelConfigForProjectPayload();

        assertThat(BitbucketUpdateBranchingModelConfigForProjectPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateBranchingModelConfigForRepositoryPayloadIsCopied() {
        final BitbucketUpdateBranchingModelConfigForRepositoryPayload fixture =
                BranchingModelCatalogFixtures.updateBranchingModelConfigForRepositoryPayload();

        assertThat(BitbucketUpdateBranchingModelConfigForRepositoryPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
