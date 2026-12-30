package io.github.piotr_janczukowicz.bitbucket.cloud.api;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.lang.reflect.Constructor;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class BitbucketSchemaPatternsTest {

    @Test
    void constructor_shouldThrow_whenInvoked() throws Exception {
        final Constructor<BitbucketSchemaPatterns> constructor = BitbucketSchemaPatterns.class.getDeclaredConstructor();
        constructor.setAccessible(true);

        final Throwable thrown = catchThrowable(constructor::newInstance);

        assertThat(thrown).hasCauseInstanceOf(UnsupportedOperationException.class);
    }

    private static Stream<Arguments> constants() {
        return Stream.of(Arguments.of("HASH", BitbucketSchemaPatterns.HASH, "[0-9a-f]{7,}?"));
    }

    @MethodSource("constants")
    @ParameterizedTest(name = "{0}")
    void constant_shouldHoldTheSpecRegex_whenItIsCompiled(
            final String constant, final Pattern pattern, final String regex) {
        assertThat(pattern.pattern()).isEqualTo(regex);
    }

    private static Stream<Arguments> matched() {
        return Stream.of(Arguments.of("HASH", BitbucketSchemaPatterns.HASH, "0000000"));
    }

    @MethodSource("matched")
    @ParameterizedTest(name = "{0}")
    void constant_shouldMatch_whenTheValueIsPlain(final String constant, final Pattern pattern, final String value) {
        assertThat(pattern.matcher(value).find()).isTrue();
    }

    private static Stream<Arguments> refused() {
        return Stream.of(Arguments.of("HASH", BitbucketSchemaPatterns.HASH, "x"));
    }

    @MethodSource("refused")
    @ParameterizedTest(name = "{0}")
    void constant_shouldNotMatch_whenTheValueIsOutsideIt(
            final String constant, final Pattern pattern, final String value) {
        assertThat(pattern.matcher(value).find()).isFalse();
    }
}
