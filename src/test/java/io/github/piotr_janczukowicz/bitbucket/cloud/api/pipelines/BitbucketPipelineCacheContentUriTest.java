package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPipelineCacheContentUriTest {

    @Test
    void toString_shouldMaskTheValue_whenUriIsACredential() {
        final BitbucketPipelineCacheContentUri value = BitbucketPipelineCacheContentUriBuilder.builder(
                        PipelinesCatalogFixtures.pipelineCacheContentUri())
                .uri("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("uri=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.uri()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
