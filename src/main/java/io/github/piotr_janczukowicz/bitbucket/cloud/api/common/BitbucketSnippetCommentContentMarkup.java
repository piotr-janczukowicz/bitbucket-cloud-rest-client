package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum BitbucketSnippetCommentContentMarkup {
    MARKDOWN("markdown"),
    CREOLE("creole"),
    PLAINTEXT("plaintext"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<BitbucketSnippetCommentContentMarkup> VALUE_INDEX =
            EnumUtils.index(BitbucketSnippetCommentContentMarkup.class, BitbucketSnippetCommentContentMarkup::value);

    private final String value;

    BitbucketSnippetCommentContentMarkup(final String value) {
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
    public static BitbucketSnippetCommentContentMarkup of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
