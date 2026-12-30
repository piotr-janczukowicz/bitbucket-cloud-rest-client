package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum BitbucketListPipelinesForRepositoryTargetSelectorType {
    BRANCH("BRANCH"),
    TAG("TAG"),
    CUSTOM("CUSTOM"),
    PULLREQUESTS("PULLREQUESTS"),
    DEFAULT("DEFAULT");

    private static final EnumUtils.ValueIndex<BitbucketListPipelinesForRepositoryTargetSelectorType> VALUE_INDEX =
            EnumUtils.index(
                    BitbucketListPipelinesForRepositoryTargetSelectorType.class,
                    BitbucketListPipelinesForRepositoryTargetSelectorType::value);

    private final String value;

    BitbucketListPipelinesForRepositoryTargetSelectorType(final String value) {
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
    public static BitbucketListPipelinesForRepositoryTargetSelectorType of(final String value) {
        return VALUE_INDEX.require(value, "list pipelines for repository target selector type");
    }
}
