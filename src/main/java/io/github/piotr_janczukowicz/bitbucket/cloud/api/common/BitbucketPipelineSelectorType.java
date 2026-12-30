package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum BitbucketPipelineSelectorType {
    BRANCHES("branches"),
    TAGS("tags"),
    BOOKMARKS("bookmarks"),
    DEFAULT("default"),
    CUSTOM("custom"),
    PULL_REQUESTS("pull-requests"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<BitbucketPipelineSelectorType> VALUE_INDEX =
            EnumUtils.index(BitbucketPipelineSelectorType.class, BitbucketPipelineSelectorType::value);

    private final String value;

    BitbucketPipelineSelectorType(final String value) {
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
    public static BitbucketPipelineSelectorType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
