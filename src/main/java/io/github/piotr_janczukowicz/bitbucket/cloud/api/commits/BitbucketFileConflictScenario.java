package io.github.piotr_janczukowicz.bitbucket.cloud.api.commits;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum BitbucketFileConflictScenario {
    DELETE_MODIFY("delete_modify"),
    MODIFY_DELETE("modify_delete"),
    CONTENT("content"),
    BINARY("binary"),
    FLAGS("flags"),
    MODE("mode"),
    TYPE("type"),
    SYMLINK("symlink"),
    DIRECTORY_FILE("directory_file"),
    FILE_DIRECTORY("file_directory"),
    ADD_RENAME("add_rename"),
    RENAME_ADD("rename_add"),
    DELETE_RENAME("delete_rename"),
    RENAME_DELETE("rename_delete"),
    RENAME("rename"),
    SUBREPO("subrepo"),
    UNKNOWN("unknown"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<BitbucketFileConflictScenario> VALUE_INDEX =
            EnumUtils.index(BitbucketFileConflictScenario.class, BitbucketFileConflictScenario::value);

    private final String value;

    BitbucketFileConflictScenario(final String value) {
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
    public static BitbucketFileConflictScenario of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
