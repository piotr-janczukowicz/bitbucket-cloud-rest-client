package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum BitbucketCurrentUserPermissionCheckType {
    CURRENT_USER_PERMISSION_CHECK("current_user_permission_check"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<BitbucketCurrentUserPermissionCheckType> VALUE_INDEX = EnumUtils.index(
            BitbucketCurrentUserPermissionCheckType.class, BitbucketCurrentUserPermissionCheckType::value);

    private final String value;

    BitbucketCurrentUserPermissionCheckType(final String value) {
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
    public static BitbucketCurrentUserPermissionCheckType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
