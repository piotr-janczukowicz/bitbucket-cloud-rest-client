package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum BitbucketWorkspaceForkingMode {
    ALLOW_FORKS("allow_forks"),
    INTERNAL_ONLY("internal_only"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<BitbucketWorkspaceForkingMode> VALUE_INDEX =
            EnumUtils.index(BitbucketWorkspaceForkingMode.class, BitbucketWorkspaceForkingMode::value);

    private final String value;

    BitbucketWorkspaceForkingMode(final String value) {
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
    public static BitbucketWorkspaceForkingMode of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
