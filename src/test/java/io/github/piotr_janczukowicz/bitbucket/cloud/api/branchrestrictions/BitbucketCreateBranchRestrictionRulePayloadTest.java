package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchrestrictions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketGroup;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class BitbucketCreateBranchRestrictionRulePayloadTest {

    private static BitbucketCreateBranchRestrictionRulePayloadBuilder valid() {
        return BitbucketCreateBranchRestrictionRulePayloadBuilder.builder(
                BranchRestrictionsCatalogFixtures.createBranchRestrictionRulePayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("kind", valid().kind(null)),
                Arguments.of("branchMatchKind", valid().branchMatchKind(null)),
                Arguments.of("pattern", valid().pattern(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final BitbucketCreateBranchRestrictionRulePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldCopyPipelinesSourceBranches_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final BitbucketCreateBranchRestrictionRulePayload value =
                BitbucketCreateBranchRestrictionRulePayloadBuilder.builder(
                                BranchRestrictionsCatalogFixtures.createBranchRestrictionRulePayload())
                        .pipelinesSourceBranches(source)
                        .build();

        source.clear();

        assertThat(value.pipelinesSourceBranches()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyUsers_whenSourceChanges() {
        final List<BitbucketAccount> source = new ArrayList<>(List.of(CommonCatalogFixtures.account()));
        final BitbucketCreateBranchRestrictionRulePayload value =
                BitbucketCreateBranchRestrictionRulePayloadBuilder.builder(
                                BranchRestrictionsCatalogFixtures.createBranchRestrictionRulePayload())
                        .users(source)
                        .build();

        source.clear();

        assertThat(value.users()).isEqualTo(List.of(CommonCatalogFixtures.account()));
    }

    @Test
    void constructor_shouldCopyGroups_whenSourceChanges() {
        final List<BitbucketGroup> source = new ArrayList<>(List.of(CommonCatalogFixtures.group()));
        final BitbucketCreateBranchRestrictionRulePayload value =
                BitbucketCreateBranchRestrictionRulePayloadBuilder.builder(
                                BranchRestrictionsCatalogFixtures.createBranchRestrictionRulePayload())
                        .groups(source)
                        .build();

        source.clear();

        assertThat(value.groups()).isEqualTo(List.of(CommonCatalogFixtures.group()));
    }

    @Test
    void constructor_shouldKeepANullValue_whenAdditionalPropertiesHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final BitbucketCreateBranchRestrictionRulePayload value =
                BitbucketCreateBranchRestrictionRulePayloadBuilder.builder(
                                BranchRestrictionsCatalogFixtures.createBranchRestrictionRulePayload())
                        .additionalProperties(values)
                        .build();

        assertThat(value.additionalProperties()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyAdditionalProperties_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final BitbucketCreateBranchRestrictionRulePayload value =
                BitbucketCreateBranchRestrictionRulePayloadBuilder.builder(
                                BranchRestrictionsCatalogFixtures.createBranchRestrictionRulePayload())
                        .additionalProperties(source)
                        .build();

        source.clear();
        nested.clear();

        assertThat(value.additionalProperties()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketCreateBranchRestrictionRulePayload value =
                BitbucketCreateBranchRestrictionRulePayloadBuilder.builder(
                                BranchRestrictionsCatalogFixtures.createBranchRestrictionRulePayload())
                        .additionalProperties(null)
                        .build();

        assertThat(value.additionalProperties()).isEmpty();
    }

    @Test
    void constructor_shouldRefuseANamedKey_whenAdditionalPropertiesHoldsType() {
        final BitbucketCreateBranchRestrictionRulePayloadBuilder builder =
                BitbucketCreateBranchRestrictionRulePayloadBuilder.builder(
                                BranchRestrictionsCatalogFixtures.createBranchRestrictionRulePayload())
                        .additionalProperties(Map.of("type", "value"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("type");
    }
}
