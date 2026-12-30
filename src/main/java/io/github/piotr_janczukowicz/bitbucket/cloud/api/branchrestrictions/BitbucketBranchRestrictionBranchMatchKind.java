package io.github.piotr_janczukowicz.bitbucket.cloud.api.branchrestrictions;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum BitbucketBranchRestrictionBranchMatchKind {
    BRANCHING_MODEL("branching_model"),
    GLOB("glob"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<BitbucketBranchRestrictionBranchMatchKind> VALUE_INDEX = EnumUtils.index(
            BitbucketBranchRestrictionBranchMatchKind.class, BitbucketBranchRestrictionBranchMatchKind::value);

    private final String value;

    BitbucketBranchRestrictionBranchMatchKind(final String value) {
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
    public static BitbucketBranchRestrictionBranchMatchKind of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
