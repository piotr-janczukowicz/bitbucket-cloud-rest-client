package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum BitbucketMergeQueuePullRequestStatus {
    QUEUED("QUEUED"),
    PROCESSING("PROCESSING"),
    AWAITING_MERGE("AWAITING_MERGE"),
    MERGE_IN_PROGRESS("MERGE_IN_PROGRESS"),
    REMOVING("REMOVING"),
    UNKNOWN("UNKNOWN"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<BitbucketMergeQueuePullRequestStatus> VALUE_INDEX =
            EnumUtils.index(BitbucketMergeQueuePullRequestStatus.class, BitbucketMergeQueuePullRequestStatus::value);

    private final String value;

    BitbucketMergeQueuePullRequestStatus(final String value) {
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
    public static BitbucketMergeQueuePullRequestStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
