package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum BitbucketCreateRepositoryPipelineScheduleTargetType {
    PIPELINE_REF_TARGET("pipeline_ref_target");

    private static final EnumUtils.ValueIndex<BitbucketCreateRepositoryPipelineScheduleTargetType> VALUE_INDEX =
            EnumUtils.index(
                    BitbucketCreateRepositoryPipelineScheduleTargetType.class,
                    BitbucketCreateRepositoryPipelineScheduleTargetType::value);

    private final String value;

    BitbucketCreateRepositoryPipelineScheduleTargetType(final String value) {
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
    public static BitbucketCreateRepositoryPipelineScheduleTargetType of(final String value) {
        return VALUE_INDEX.require(value, "create repository pipeline schedule target type");
    }
}
