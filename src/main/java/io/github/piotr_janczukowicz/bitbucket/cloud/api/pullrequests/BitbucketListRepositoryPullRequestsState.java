package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum BitbucketListRepositoryPullRequestsState {
    OPEN("OPEN"),
    MERGED("MERGED"),
    DECLINED("DECLINED"),
    SUPERSEDED("SUPERSEDED");

    private static final EnumUtils.ValueIndex<BitbucketListRepositoryPullRequestsState> VALUE_INDEX = EnumUtils.index(
            BitbucketListRepositoryPullRequestsState.class, BitbucketListRepositoryPullRequestsState::value);

    private final String value;

    BitbucketListRepositoryPullRequestsState(final String value) {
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
    public static BitbucketListRepositoryPullRequestsState of(final String value) {
        return VALUE_INDEX.require(value, "list repository pull requests state");
    }
}
