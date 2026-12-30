package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPipelineStepStateCompletedNotRunTest {

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketPipelineStepStateCompletedNotRun value =
                BitbucketPipelineStepStateCompletedNotRunBuilder.builder(
                                PipelinesCatalogFixtures.pipelineStepStateCompletedNotRun())
                        .additionalProperties(null)
                        .build();

        assertThat(value.additionalProperties()).isEmpty();
    }
}
