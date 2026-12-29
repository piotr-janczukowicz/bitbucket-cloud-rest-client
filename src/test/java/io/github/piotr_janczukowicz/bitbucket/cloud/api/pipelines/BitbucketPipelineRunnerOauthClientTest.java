package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPipelineRunnerOauthClientTest {

    @Test
    void constructor_shouldKeepANullValue_whenAdditionalPropertiesHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final BitbucketPipelineRunnerOauthClient value = BitbucketPipelineRunnerOauthClientBuilder.builder(
                        PipelinesCatalogFixtures.pipelineRunnerOauthClient())
                .additionalProperties(values)
                .build();

        assertThat(value.additionalProperties()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyAdditionalProperties_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final BitbucketPipelineRunnerOauthClient value = BitbucketPipelineRunnerOauthClientBuilder.builder(
                        PipelinesCatalogFixtures.pipelineRunnerOauthClient())
                .additionalProperties(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.additionalProperties()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketPipelineRunnerOauthClient value = BitbucketPipelineRunnerOauthClientBuilder.builder(
                        PipelinesCatalogFixtures.pipelineRunnerOauthClient())
                .additionalProperties(null)
                .build();

        assertThat(value.additionalProperties()).isEmpty();
    }

    @Test
    void constructor_shouldRefuseANamedKey_whenAdditionalPropertiesHoldsType() {
        final BitbucketPipelineRunnerOauthClientBuilder builder = BitbucketPipelineRunnerOauthClientBuilder.builder(
                        PipelinesCatalogFixtures.pipelineRunnerOauthClient())
                .additionalProperties(Map.of("type", "value"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("type");
    }

    @Test
    void toString_shouldMaskTheValue_whenSecretIsACredential() {
        final BitbucketPipelineRunnerOauthClient value = BitbucketPipelineRunnerOauthClientBuilder.builder(
                        PipelinesCatalogFixtures.pipelineRunnerOauthClient())
                .secret("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("secret=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.secret()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenTokenEndpointIsACredential() {
        final BitbucketPipelineRunnerOauthClient value = BitbucketPipelineRunnerOauthClientBuilder.builder(
                        PipelinesCatalogFixtures.pipelineRunnerOauthClient())
                .tokenEndpoint("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("tokenEndpoint=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.tokenEndpoint()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
