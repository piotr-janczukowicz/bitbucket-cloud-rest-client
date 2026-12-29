package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum BitbucketParticipantRole {
    PARTICIPANT("PARTICIPANT"),
    REVIEWER("REVIEWER"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<BitbucketParticipantRole> VALUE_INDEX =
            EnumUtils.index(BitbucketParticipantRole.class, BitbucketParticipantRole::value);

    private final String value;

    BitbucketParticipantRole(final String value) {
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
    public static BitbucketParticipantRole of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
