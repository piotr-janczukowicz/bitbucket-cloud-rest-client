package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum BitbucketCreateRepositoryPipelineScheduleTargetRefType {
    BRANCH("branch");

    private static final EnumUtils.ValueIndex<BitbucketCreateRepositoryPipelineScheduleTargetRefType> VALUE_INDEX =
            EnumUtils.index(
                    BitbucketCreateRepositoryPipelineScheduleTargetRefType.class,
                    BitbucketCreateRepositoryPipelineScheduleTargetRefType::value);

    private final String value;

    BitbucketCreateRepositoryPipelineScheduleTargetRefType(final String value) {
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
    public static BitbucketCreateRepositoryPipelineScheduleTargetRefType of(final String value) {
        return VALUE_INDEX.require(value, "create repository pipeline schedule target ref type");
    }
}
