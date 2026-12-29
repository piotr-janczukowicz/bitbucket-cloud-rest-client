package io.github.piotr_janczukowicz.bitbucket.cloud.api.reports;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum BitbucketReportAnnotationSeverity {
    CRITICAL("CRITICAL"),
    HIGH("HIGH"),
    MEDIUM("MEDIUM"),
    LOW("LOW"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<BitbucketReportAnnotationSeverity> VALUE_INDEX =
            EnumUtils.index(BitbucketReportAnnotationSeverity.class, BitbucketReportAnnotationSeverity::value);

    private final String value;

    BitbucketReportAnnotationSeverity(final String value) {
        this.value = value;
    }

    @JsonValue
    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    @JsonCreator
    public static BitbucketReportAnnotationSeverity of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
