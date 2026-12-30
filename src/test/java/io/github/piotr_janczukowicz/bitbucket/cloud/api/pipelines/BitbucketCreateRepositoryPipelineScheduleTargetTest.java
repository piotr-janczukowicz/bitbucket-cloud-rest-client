package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class BitbucketCreateRepositoryPipelineScheduleTargetTest {

    private static BitbucketCreateRepositoryPipelineScheduleTargetBuilder valid() {
        return BitbucketCreateRepositoryPipelineScheduleTargetBuilder.builder(
                PipelinesCatalogFixtures.createRepositoryPipelineScheduleTarget());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("type", valid().type(null)),
                Arguments.of("selector", valid().selector(null)),
                Arguments.of("refName", valid().refName(null)),
                Arguments.of("refType", valid().refType(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final BitbucketCreateRepositoryPipelineScheduleTargetBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
