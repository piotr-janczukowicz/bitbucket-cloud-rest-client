package io.github.piotr_janczukowicz.bitbucket.cloud.api.reports;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;
import java.math.BigDecimal;

@ValueUnion(
        string = BitbucketReportDataValue.Text.class,
        number = BitbucketReportDataValue.DecimalValue.class,
        flag = BitbucketReportDataValue.Flag.class,
        object = BitbucketReportDataValueLink.class,
        unknown = BitbucketReportDataValueUnknown.class)
public sealed interface BitbucketReportDataValue
        permits BitbucketReportDataValue.Text,
                BitbucketReportDataValue.DecimalValue,
                BitbucketReportDataValue.Flag,
                BitbucketReportDataValueLink,
                BitbucketReportDataValueUnknown {

    static BitbucketReportDataValue of(final String value) {
        return new Text(value);
    }

    static BitbucketReportDataValue of(final BigDecimal value) {
        return new DecimalValue(value);
    }

    static BitbucketReportDataValue of(final boolean value) {
        return new Flag(value);
    }

    record Text(@JsonValue String value) implements BitbucketReportDataValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }

    record DecimalValue(@JsonValue BigDecimal value) implements BitbucketReportDataValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public DecimalValue {
            requireNonNull(value, "value");
        }
    }

    record Flag(@JsonValue boolean value) implements BitbucketReportDataValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Flag {
            // The value needs no check; this constructor marks the JSON value as the whole record.
        }
    }
}
