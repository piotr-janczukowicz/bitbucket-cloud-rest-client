package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum BitbucketUpdateExplicitGroupPermissionForRepositoryPermission {
    READ("read"),
    WRITE("write"),
    ADMIN("admin");

    private static final EnumUtils.ValueIndex<BitbucketUpdateExplicitGroupPermissionForRepositoryPermission>
            VALUE_INDEX = EnumUtils.index(
                    BitbucketUpdateExplicitGroupPermissionForRepositoryPermission.class,
                    BitbucketUpdateExplicitGroupPermissionForRepositoryPermission::value);

    private final String value;

    BitbucketUpdateExplicitGroupPermissionForRepositoryPermission(final String value) {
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
    public static BitbucketUpdateExplicitGroupPermissionForRepositoryPermission of(final String value) {
        return VALUE_INDEX.require(value, "update explicit group permission for repository permission");
    }
}
