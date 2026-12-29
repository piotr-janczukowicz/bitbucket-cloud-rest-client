package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchrestrictions;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum BitbucketBranchRestrictionBranchType {
    FEATURE("feature"),
    BUGFIX("bugfix"),
    RELEASE("release"),
    HOTFIX("hotfix"),
    DEVELOPMENT("development"),
    PRODUCTION("production"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<BitbucketBranchRestrictionBranchType> VALUE_INDEX =
            EnumUtils.index(BitbucketBranchRestrictionBranchType.class, BitbucketBranchRestrictionBranchType::value);

    private final String value;

    BitbucketBranchRestrictionBranchType(final String value) {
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
    public static BitbucketBranchRestrictionBranchType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
