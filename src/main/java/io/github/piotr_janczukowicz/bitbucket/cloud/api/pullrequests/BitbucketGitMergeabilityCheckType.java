package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum BitbucketGitMergeabilityCheckType {
    GIT_MERGEABILITY_CHECK("git_mergeability_check"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<BitbucketGitMergeabilityCheckType> VALUE_INDEX =
            EnumUtils.index(BitbucketGitMergeabilityCheckType.class, BitbucketGitMergeabilityCheckType::value);

    private final String value;

    BitbucketGitMergeabilityCheckType(final String value) {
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
    public static BitbucketGitMergeabilityCheckType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
