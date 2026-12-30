package io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum BitbucketListRepositoriesInWorkspaceRole {
    ADMIN("admin"),
    CONTRIBUTOR("contributor"),
    MEMBER("member"),
    OWNER("owner");

    private static final EnumUtils.ValueIndex<BitbucketListRepositoriesInWorkspaceRole> VALUE_INDEX = EnumUtils.index(
            BitbucketListRepositoriesInWorkspaceRole.class, BitbucketListRepositoriesInWorkspaceRole::value);

    private final String value;

    BitbucketListRepositoriesInWorkspaceRole(final String value) {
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
    public static BitbucketListRepositoriesInWorkspaceRole of(final String value) {
        return VALUE_INDEX.require(value, "list repositories in workspace role");
    }
}
