package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum BitbucketPullRequestStateCheckType {
    PULLREQUEST_STATE_CHECK("pullrequest_state_check"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<BitbucketPullRequestStateCheckType> VALUE_INDEX =
            EnumUtils.index(BitbucketPullRequestStateCheckType.class, BitbucketPullRequestStateCheckType::value);

    private final String value;

    BitbucketPullRequestStateCheckType(final String value) {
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
    public static BitbucketPullRequestStateCheckType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
