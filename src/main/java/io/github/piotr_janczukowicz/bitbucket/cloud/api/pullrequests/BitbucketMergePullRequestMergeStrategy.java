package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum BitbucketMergePullRequestMergeStrategy {
    MERGE_COMMIT("merge_commit"),
    SQUASH("squash"),
    FAST_FORWARD("fast_forward"),
    SQUASH_FAST_FORWARD("squash_fast_forward"),
    REBASE_FAST_FORWARD("rebase_fast_forward"),
    REBASE_MERGE("rebase_merge");

    private static final EnumUtils.ValueIndex<BitbucketMergePullRequestMergeStrategy> VALUE_INDEX = EnumUtils.index(
            BitbucketMergePullRequestMergeStrategy.class, BitbucketMergePullRequestMergeStrategy::value);

    private final String value;

    BitbucketMergePullRequestMergeStrategy(final String value) {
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
    public static BitbucketMergePullRequestMergeStrategy of(final String value) {
        return VALUE_INDEX.require(value, "merge pull request merge strategy");
    }
}
