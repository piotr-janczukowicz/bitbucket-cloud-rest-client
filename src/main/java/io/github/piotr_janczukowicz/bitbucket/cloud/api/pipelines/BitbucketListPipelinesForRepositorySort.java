package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum BitbucketListPipelinesForRepositorySort {
    CREATOR_UUID("creator.uuid"),
    CREATED_ON("created_on"),
    RUN_CREATION_DATE("run_creation_date");

    private static final EnumUtils.ValueIndex<BitbucketListPipelinesForRepositorySort> VALUE_INDEX = EnumUtils.index(
            BitbucketListPipelinesForRepositorySort.class, BitbucketListPipelinesForRepositorySort::value);

    private final String value;

    BitbucketListPipelinesForRepositorySort(final String value) {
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
    public static BitbucketListPipelinesForRepositorySort of(final String value) {
        return VALUE_INDEX.require(value, "list pipelines for repository sort");
    }
}
