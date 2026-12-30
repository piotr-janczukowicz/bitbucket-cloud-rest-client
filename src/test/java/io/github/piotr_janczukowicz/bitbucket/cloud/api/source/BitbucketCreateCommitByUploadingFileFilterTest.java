package io.github.piotr_janczukowicz.bitbucket.cloud.api.source;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketCreateCommitByUploadingFileFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final BitbucketCreateCommitByUploadingFileFilter filter =
                BitbucketCreateCommitByUploadingFileFilterBuilder.builder()
                        .message("message")
                        .author("author")
                        .parents("parents")
                        .files("files")
                        .branch("branch")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("message", "message"),
                        Map.entry("author", "author"),
                        Map.entry("parents", "parents"),
                        Map.entry("files", "files"),
                        Map.entry("branch", "branch"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final BitbucketCreateCommitByUploadingFileFilter filter =
                BitbucketCreateCommitByUploadingFileFilterBuilder.builder()
                        .message("message")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("message", "message"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final BitbucketCreateCommitByUploadingFileFilter filter = BitbucketCreateCommitByUploadingFileFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
