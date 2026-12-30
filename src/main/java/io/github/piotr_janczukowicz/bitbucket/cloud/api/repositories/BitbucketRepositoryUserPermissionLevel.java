package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum BitbucketRepositoryUserPermissionLevel {
    READ("read"),
    WRITE("write"),
    ADMIN("admin"),
    NONE("none"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<BitbucketRepositoryUserPermissionLevel> VALUE_INDEX = EnumUtils.index(
            BitbucketRepositoryUserPermissionLevel.class, BitbucketRepositoryUserPermissionLevel::value);

    private final String value;

    BitbucketRepositoryUserPermissionLevel(final String value) {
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
    public static BitbucketRepositoryUserPermissionLevel of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
