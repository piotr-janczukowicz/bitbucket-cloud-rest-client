package io.github.piotr_janczukowicz.bitbucket.cloud.api.commits;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum BitbucketDiffStatStatus {
    ADDED("added"),
    REMOVED("removed"),
    MODIFIED("modified"),
    RENAMED("renamed"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<BitbucketDiffStatStatus> VALUE_INDEX =
            EnumUtils.index(BitbucketDiffStatStatus.class, BitbucketDiffStatStatus::value);

    private final String value;

    BitbucketDiffStatStatus(final String value) {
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
    public static BitbucketDiffStatStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
