package io.github.piotr_janczukowicz.bitbucket.cloud.api.reports;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum BitbucketReportAnnotationResult {
    PASSED("PASSED"),
    FAILED("FAILED"),
    SKIPPED("SKIPPED"),
    IGNORED("IGNORED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<BitbucketReportAnnotationResult> VALUE_INDEX =
            EnumUtils.index(BitbucketReportAnnotationResult.class, BitbucketReportAnnotationResult::value);

    private final String value;

    BitbucketReportAnnotationResult(final String value) {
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
    public static BitbucketReportAnnotationResult of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
