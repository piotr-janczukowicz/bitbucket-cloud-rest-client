package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum BitbucketSearchCodeConfigSearchMode {
    LEXICAL("LEXICAL");

    private static final EnumUtils.ValueIndex<BitbucketSearchCodeConfigSearchMode> VALUE_INDEX =
            EnumUtils.index(BitbucketSearchCodeConfigSearchMode.class, BitbucketSearchCodeConfigSearchMode::value);

    private final String value;

    BitbucketSearchCodeConfigSearchMode(final String value) {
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
     * @return the matching constant
     * @throws NullPointerException if {@code value} is {@code null}
     * @throws IllegalArgumentException if no constant has {@code value}
     */
    @JsonCreator
    public static BitbucketSearchCodeConfigSearchMode of(final String value) {
        return VALUE_INDEX.require(value, "search code config search mode");
    }
}
