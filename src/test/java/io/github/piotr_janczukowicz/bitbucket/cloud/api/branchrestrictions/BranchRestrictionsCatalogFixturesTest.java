package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchrestrictions;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BranchRestrictionsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenBranchRestrictionIsCopied() {
        final BitbucketBranchRestriction fixture = BranchRestrictionsCatalogFixtures.branchRestriction();

        assertThat(BitbucketBranchRestrictionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchRestrictionLinksIsCopied() {
        final BitbucketBranchRestrictionLinks fixture = BranchRestrictionsCatalogFixtures.branchRestrictionLinks();

        assertThat(BitbucketBranchRestrictionLinksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchRestrictionLinksSelfIsCopied() {
        final BitbucketBranchRestrictionLinksSelf fixture =
                BranchRestrictionsCatalogFixtures.branchRestrictionLinksSelf();

        assertThat(BitbucketBranchRestrictionLinksSelfBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateBranchRestrictionRulePayloadIsCopied() {
        final BitbucketCreateBranchRestrictionRulePayload fixture =
                BranchRestrictionsCatalogFixtures.createBranchRestrictionRulePayload();

        assertThat(BitbucketCreateBranchRestrictionRulePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListBranchRestrictionsFilterIsCopied() {
        final BitbucketListBranchRestrictionsFilter fixture =
                BranchRestrictionsCatalogFixtures.listBranchRestrictionsFilter();

        assertThat(BitbucketListBranchRestrictionsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedBranchRestrictionsIsCopied() {
        final BitbucketPaginatedBranchRestrictions fixture =
                BranchRestrictionsCatalogFixtures.paginatedBranchRestrictions();

        assertThat(BitbucketPaginatedBranchRestrictionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateBranchRestrictionRulePayloadIsCopied() {
        final BitbucketUpdateBranchRestrictionRulePayload fixture =
                BranchRestrictionsCatalogFixtures.updateBranchRestrictionRulePayload();

        assertThat(BitbucketUpdateBranchRestrictionRulePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
