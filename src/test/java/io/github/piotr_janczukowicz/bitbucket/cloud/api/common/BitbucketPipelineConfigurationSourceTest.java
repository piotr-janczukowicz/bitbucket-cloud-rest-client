package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPipelineConfigurationSourceTest {

    @Test
    void constructor_shouldRefuseNull_whenSourceIsNull() {
        final BitbucketPipelineConfigurationSourceBuilder builder = BitbucketPipelineConfigurationSourceBuilder.builder(
                        CommonCatalogFixtures.pipelineConfigurationSource())
                .source(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("source");
    }

    @Test
    void constructor_shouldRefuseNull_whenUriIsNull() {
        final BitbucketPipelineConfigurationSourceBuilder builder = BitbucketPipelineConfigurationSourceBuilder.builder(
                        CommonCatalogFixtures.pipelineConfigurationSource())
                .uri(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("uri");
    }
}
