package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum BitbucketBranchMergeStrategy {
    MERGE_COMMIT("merge_commit"),
    SQUASH("squash"),
    FAST_FORWARD("fast_forward"),
    SQUASH_FAST_FORWARD("squash_fast_forward"),
    REBASE_FAST_FORWARD("rebase_fast_forward"),
    REBASE_MERGE("rebase_merge"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<BitbucketBranchMergeStrategy> VALUE_INDEX =
            EnumUtils.index(BitbucketBranchMergeStrategy.class, BitbucketBranchMergeStrategy::value);

    private final String value;

    BitbucketBranchMergeStrategy(final String value) {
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
    public static BitbucketBranchMergeStrategy of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
