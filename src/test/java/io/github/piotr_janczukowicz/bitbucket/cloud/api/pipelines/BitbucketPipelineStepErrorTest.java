package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPipelineStepErrorTest {

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketPipelineStepError value = BitbucketPipelineStepErrorBuilder.builder(
                        PipelinesCatalogFixtures.pipelineStepError())
                .additionalProperties(null)
                .build();

        assertThat(value.additionalProperties()).isEmpty();
    }
}
