package io.github.piotr_janczukowicz.bitbucket.cloud.api.snippets;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum BitbucketListSnippetsInWorkspaceRole {
    OWNER("owner"),
    CONTRIBUTOR("contributor"),
    MEMBER("member");

    private static final EnumUtils.ValueIndex<BitbucketListSnippetsInWorkspaceRole> VALUE_INDEX =
            EnumUtils.index(BitbucketListSnippetsInWorkspaceRole.class, BitbucketListSnippetsInWorkspaceRole::value);

    private final String value;

    BitbucketListSnippetsInWorkspaceRole(final String value) {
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
    public static BitbucketListSnippetsInWorkspaceRole of(final String value) {
        return VALUE_INDEX.require(value, "list snippets in workspace role");
    }
}
