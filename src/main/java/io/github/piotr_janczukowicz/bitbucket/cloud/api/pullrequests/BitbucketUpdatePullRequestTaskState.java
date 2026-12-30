package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum BitbucketUpdatePullRequestTaskState {
    RESOLVED("RESOLVED"),
    UNRESOLVED("UNRESOLVED");

    private static final EnumUtils.ValueIndex<BitbucketUpdatePullRequestTaskState> VALUE_INDEX =
            EnumUtils.index(BitbucketUpdatePullRequestTaskState.class, BitbucketUpdatePullRequestTaskState::value);

    private final String value;

    BitbucketUpdatePullRequestTaskState(final String value) {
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
    public static BitbucketUpdatePullRequestTaskState of(final String value) {
        return VALUE_INDEX.require(value, "update pull request task state");
    }
}
