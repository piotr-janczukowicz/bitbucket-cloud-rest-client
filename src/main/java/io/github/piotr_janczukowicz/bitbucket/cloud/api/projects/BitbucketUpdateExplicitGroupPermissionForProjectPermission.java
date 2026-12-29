package io.github.piotr_janczukowicz.bitbucket.cloud.api.projects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum BitbucketUpdateExplicitGroupPermissionForProjectPermission {
    READ("read"),
    WRITE("write"),
    CREATE_REPO("create-repo"),
    ADMIN("admin");

    private static final EnumUtils.ValueIndex<BitbucketUpdateExplicitGroupPermissionForProjectPermission> VALUE_INDEX =
            EnumUtils.index(
                    BitbucketUpdateExplicitGroupPermissionForProjectPermission.class,
                    BitbucketUpdateExplicitGroupPermissionForProjectPermission::value);

    private final String value;

    BitbucketUpdateExplicitGroupPermissionForProjectPermission(final String value) {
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
    public static BitbucketUpdateExplicitGroupPermissionForProjectPermission of(final String value) {
        return VALUE_INDEX.require(value, "update explicit group permission for project permission");
    }
}
