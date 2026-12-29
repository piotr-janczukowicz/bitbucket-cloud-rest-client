package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum BitbucketListPipelinesForRepositoryStatus {
    PARSING("PARSING"),
    PENDING("PENDING"),
    PAUSED("PAUSED"),
    HALTED("HALTED"),
    BUILDING("BUILDING"),
    ERROR("ERROR"),
    PASSED("PASSED"),
    FAILED("FAILED"),
    STOPPED("STOPPED"),
    UNKNOWN("UNKNOWN");

    private static final EnumUtils.ValueIndex<BitbucketListPipelinesForRepositoryStatus> VALUE_INDEX = EnumUtils.index(
            BitbucketListPipelinesForRepositoryStatus.class, BitbucketListPipelinesForRepositoryStatus::value);

    private final String value;

    BitbucketListPipelinesForRepositoryStatus(final String value) {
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
    public static BitbucketListPipelinesForRepositoryStatus of(final String value) {
        return VALUE_INDEX.require(value, "list pipelines for repository status");
    }
}
