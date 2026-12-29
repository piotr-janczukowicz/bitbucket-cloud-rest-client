package io.github.piotr_janczukowicz.bitbucket.cloud.api.source;

import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.CommonCatalogFixtures;
import java.util.List;
import java.util.Map;

public final class SourceCatalogFixtures {

    private SourceCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static BitbucketCreateCommitByUploadingFileFilter createCommitByUploadingFileFilter() {
        return BitbucketCreateCommitByUploadingFileFilterBuilder.builder()
                .message("message")
                .author("author")
                .parents("parents")
                .files("files")
                .branch("branch")
                .build();
    }

    public static BitbucketListDirectoryContentsFilter listDirectoryContentsFilter() {
        return BitbucketListDirectoryContentsFilterBuilder.builder()
                .q("q")
                .sort("sort")
                .maxDepth(1)
                .build();
    }

    public static BitbucketListFileHistoryFilter listFileHistoryFilter() {
        return BitbucketListFileHistoryFilterBuilder.builder()
                .renames("renames")
                .q("q")
                .sort("sort")
                .build();
    }

    public static BitbucketPaginatedFiles paginatedFiles() {
        return BitbucketPaginatedFilesBuilder.builder()
                .size(1)
                .page(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .values(List.of(CommonCatalogFixtures.commitFile()))
                .build();
    }

    public static BitbucketPaginatedTreeEntries paginatedTreeEntries() {
        return BitbucketPaginatedTreeEntriesBuilder.builder()
                .size(1)
                .page(1)
                .pagelen(1)
                .next("next")
                .previous("previous")
                .values(List.of(treeEntry()))
                .build();
    }

    public static BitbucketTreeEntry treeEntry() {
        return BitbucketTreeEntryBuilder.builder()
                .type("type")
                .path("path")
                .commit(CommonCatalogFixtures.commit())
                .additionalProperties(Map.of())
                .build();
    }
}
