package io.github.piotr_janczukowicz.bitbucket.cloud.api.source;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class SourceCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCreateCommitByUploadingFileFilterIsCopied() {
        final BitbucketCreateCommitByUploadingFileFilter fixture =
                SourceCatalogFixtures.createCommitByUploadingFileFilter();

        assertThat(BitbucketCreateCommitByUploadingFileFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListDirectoryContentsFilterIsCopied() {
        final BitbucketListDirectoryContentsFilter fixture = SourceCatalogFixtures.listDirectoryContentsFilter();

        assertThat(BitbucketListDirectoryContentsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListFileHistoryFilterIsCopied() {
        final BitbucketListFileHistoryFilter fixture = SourceCatalogFixtures.listFileHistoryFilter();

        assertThat(BitbucketListFileHistoryFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedFilesIsCopied() {
        final BitbucketPaginatedFiles fixture = SourceCatalogFixtures.paginatedFiles();

        assertThat(BitbucketPaginatedFilesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPaginatedTreeEntriesIsCopied() {
        final BitbucketPaginatedTreeEntries fixture = SourceCatalogFixtures.paginatedTreeEntries();

        assertThat(BitbucketPaginatedTreeEntriesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTreeEntryIsCopied() {
        final BitbucketTreeEntry fixture = SourceCatalogFixtures.treeEntry();

        assertThat(BitbucketTreeEntryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
