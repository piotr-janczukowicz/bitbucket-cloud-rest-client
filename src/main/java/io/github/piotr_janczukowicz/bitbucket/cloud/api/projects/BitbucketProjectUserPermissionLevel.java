package io.github.piotr_janczukowicz.bitbucket.cloud.api.projects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum BitbucketProjectUserPermissionLevel {
    READ("read"),
    WRITE("write"),
    CREATE_REPO("create-repo"),
    ADMIN("admin"),
    NONE("none"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<BitbucketProjectUserPermissionLevel> VALUE_INDEX =
            EnumUtils.index(BitbucketProjectUserPermissionLevel.class, BitbucketProjectUserPermissionLevel::value);

    private final String value;

    BitbucketProjectUserPermissionLevel(final String value) {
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
    public static BitbucketProjectUserPermissionLevel of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
