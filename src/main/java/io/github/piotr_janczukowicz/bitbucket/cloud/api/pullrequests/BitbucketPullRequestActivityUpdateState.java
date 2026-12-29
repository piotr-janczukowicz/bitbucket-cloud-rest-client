package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum BitbucketPullRequestActivityUpdateState {
    OPEN("OPEN"),
    MERGED("MERGED"),
    DECLINED("DECLINED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<BitbucketPullRequestActivityUpdateState> VALUE_INDEX = EnumUtils.index(
            BitbucketPullRequestActivityUpdateState.class, BitbucketPullRequestActivityUpdateState::value);

    private final String value;

    BitbucketPullRequestActivityUpdateState(final String value) {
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
    public static BitbucketPullRequestActivityUpdateState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
