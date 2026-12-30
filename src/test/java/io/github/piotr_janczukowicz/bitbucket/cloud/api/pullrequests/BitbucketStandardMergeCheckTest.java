package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class BitbucketStandardMergeCheckTest {

    private static BitbucketStandardMergeCheckBuilder valid() {
        return BitbucketStandardMergeCheckBuilder.builder(PullRequestsCatalogFixtures.standardMergeCheck());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("type", valid().type(null)),
                Arguments.of("status", valid().status(null)),
                Arguments.of("check", valid().check(null)),
                Arguments.of("requirement", valid().requirement(null)),
                Arguments.of("observed", valid().observed(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final BitbucketStandardMergeCheckBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketStandardMergeCheck value = BitbucketStandardMergeCheckBuilder.builder(
                        PullRequestsCatalogFixtures.standardMergeCheck())
                .additionalProperties(null)
                .build();

        assertThat(value.additionalProperties()).isEmpty();
    }
}
