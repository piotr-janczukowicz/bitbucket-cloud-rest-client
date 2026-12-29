package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class BitbucketMergeQueueTest {

    private static BitbucketMergeQueueBuilder valid() {
        return BitbucketMergeQueueBuilder.builder(CommonCatalogFixtures.mergeQueue());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("uuid", valid().uuid(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("state", valid().state(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final BitbucketMergeQueueBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketMergeQueue value = BitbucketMergeQueueBuilder.builder(CommonCatalogFixtures.mergeQueue())
                .additionalProperties(null)
                .build();

        assertThat(value.additionalProperties()).isEmpty();
    }
}
