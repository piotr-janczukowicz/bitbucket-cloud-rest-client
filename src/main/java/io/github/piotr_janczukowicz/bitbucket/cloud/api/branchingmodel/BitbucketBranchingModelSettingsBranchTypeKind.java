package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum BitbucketBranchingModelSettingsBranchTypeKind {
    FEATURE("feature"),
    BUGFIX("bugfix"),
    RELEASE("release"),
    HOTFIX("hotfix"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<BitbucketBranchingModelSettingsBranchTypeKind> VALUE_INDEX =
            EnumUtils.index(
                    BitbucketBranchingModelSettingsBranchTypeKind.class,
                    BitbucketBranchingModelSettingsBranchTypeKind::value);

    private final String value;

    BitbucketBranchingModelSettingsBranchTypeKind(final String value) {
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
    public static BitbucketBranchingModelSettingsBranchTypeKind of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
