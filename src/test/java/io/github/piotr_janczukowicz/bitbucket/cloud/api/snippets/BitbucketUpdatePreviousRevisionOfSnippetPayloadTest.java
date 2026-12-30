package io.github.piotr_janczukowicz.bitbucket.cloud.api.snippets;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketSnippetFile;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketUpdatePreviousRevisionOfSnippetPayloadTest {

    @Test
    void constructor_shouldCopyFiles_whenSourceChanges() {
        final Map<String, BitbucketSnippetFile> source =
                new HashMap<>(Map.of("key", CommonCatalogFixtures.snippetFile()));
        final BitbucketUpdatePreviousRevisionOfSnippetPayload value =
                BitbucketUpdatePreviousRevisionOfSnippetPayloadBuilder.builder(
                                SnippetsCatalogFixtures.updatePreviousRevisionOfSnippetPayload())
                        .files(source)
                        .build();

        source.clear();

        assertThat(value.files()).isEqualTo(Map.of("key", CommonCatalogFixtures.snippetFile()));
    }

    @Test
    void constructor_shouldKeepANullValue_whenAdditionalPropertiesHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final BitbucketUpdatePreviousRevisionOfSnippetPayload value =
                BitbucketUpdatePreviousRevisionOfSnippetPayloadBuilder.builder(
                                SnippetsCatalogFixtures.updatePreviousRevisionOfSnippetPayload())
                        .additionalProperties(values)
                        .build();

        assertThat(value.additionalProperties()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyAdditionalProperties_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final BitbucketUpdatePreviousRevisionOfSnippetPayload value =
                BitbucketUpdatePreviousRevisionOfSnippetPayloadBuilder.builder(
                                SnippetsCatalogFixtures.updatePreviousRevisionOfSnippetPayload())
                        .additionalProperties(source)
                        .build();

        source.clear();
        nested.clear();

        assertThat(value.additionalProperties()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketUpdatePreviousRevisionOfSnippetPayload value =
                BitbucketUpdatePreviousRevisionOfSnippetPayloadBuilder.builder(
                                SnippetsCatalogFixtures.updatePreviousRevisionOfSnippetPayload())
                        .additionalProperties(null)
                        .build();

        assertThat(value.additionalProperties()).isEmpty();
    }

    @Test
    void constructor_shouldRefuseANamedKey_whenAdditionalPropertiesHoldsType() {
        final BitbucketUpdatePreviousRevisionOfSnippetPayloadBuilder builder =
                BitbucketUpdatePreviousRevisionOfSnippetPayloadBuilder.builder(
                                SnippetsCatalogFixtures.updatePreviousRevisionOfSnippetPayload())
                        .additionalProperties(Map.of("type", "value"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("type");
    }
}
