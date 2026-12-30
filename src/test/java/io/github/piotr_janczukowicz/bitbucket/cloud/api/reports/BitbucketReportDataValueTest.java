package io.github.piotr_janczukowicz.bitbucket.cloud.api.reports;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketReportDataValueTest {

    @Test
    void of_shouldGiveText() {
        final BitbucketReportDataValue value = BitbucketReportDataValue.of("text");

        assertThat(value).isEqualTo(new BitbucketReportDataValue.Text("text"));
    }

    @Test
    void of_shouldGiveDecimalValue() {
        final BitbucketReportDataValue value = BitbucketReportDataValue.of(new BigDecimal("1.5"));

        assertThat(value).isEqualTo(new BitbucketReportDataValue.DecimalValue(new BigDecimal("1.5")));
    }

    @Test
    void of_shouldGiveFlag() {
        final BitbucketReportDataValue value = BitbucketReportDataValue.of(true);

        assertThat(value).isEqualTo(new BitbucketReportDataValue.Flag(true));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new BitbucketReportDataValue.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenDecimalValueValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new BitbucketReportDataValue.DecimalValue(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenBitbucketReportDataValueUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new BitbucketReportDataValueUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldKeepTheValue_whenBitbucketReportDataValueUnknownIsGivenOne() {
        final BitbucketReportDataValueUnknown value = new BitbucketReportDataValueUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }

    @Test
    void toString_shouldNameNoValue_whenBitbucketReportDataValueUnknownHoldsAMap() {
        final BitbucketReportDataValueUnknown unknown =
                new BitbucketReportDataValueUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString()).isEqualTo("BitbucketReportDataValueUnknown[keys=[key]]");
    }

    @Test
    void toString_shouldNameNoValue_whenBitbucketReportDataValueUnknownHoldsAList() {
        final BitbucketReportDataValueUnknown unknown = new BitbucketReportDataValueUnknown(List.of("secret-value"));

        assertThat(unknown.toString()).isEqualTo("BitbucketReportDataValueUnknown[type=List]");
    }

    @Test
    void toString_shouldNameNoValue_whenBitbucketReportDataValueUnknownHoldsAFlag() {
        final BitbucketReportDataValueUnknown unknown = new BitbucketReportDataValueUnknown(true);

        assertThat(unknown.toString()).isEqualTo("BitbucketReportDataValueUnknown[type=Boolean]");
    }
}
