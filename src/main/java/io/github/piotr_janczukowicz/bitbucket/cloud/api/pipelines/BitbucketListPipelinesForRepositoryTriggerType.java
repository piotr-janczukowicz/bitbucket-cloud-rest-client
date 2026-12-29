package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum BitbucketListPipelinesForRepositoryTriggerType {
    PUSH("PUSH"),
    MANUAL("MANUAL"),
    SCHEDULED("SCHEDULED"),
    PARENT_STEP("PARENT_STEP");

    private static final EnumUtils.ValueIndex<BitbucketListPipelinesForRepositoryTriggerType> VALUE_INDEX =
            EnumUtils.index(
                    BitbucketListPipelinesForRepositoryTriggerType.class,
                    BitbucketListPipelinesForRepositoryTriggerType::value);

    private final String value;

    BitbucketListPipelinesForRepositoryTriggerType(final String value) {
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
    public static BitbucketListPipelinesForRepositoryTriggerType of(final String value) {
        return VALUE_INDEX.require(value, "list pipelines for repository trigger type");
    }
}
