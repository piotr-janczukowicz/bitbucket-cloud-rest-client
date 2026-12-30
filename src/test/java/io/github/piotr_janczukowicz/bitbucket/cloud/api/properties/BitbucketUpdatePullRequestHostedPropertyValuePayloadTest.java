package io.github.piotr_janczukowicz.bitbucket.cloud.api.properties;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketUpdatePullRequestHostedPropertyValuePayloadTest {

    @Test
    void constructor_shouldCopyAttributes_whenSourceChanges() {
        final List<BitbucketApplicationPropertyAttribute> source =
                new ArrayList<>(List.of(BitbucketApplicationPropertyAttribute.PUBLIC));
        final BitbucketUpdatePullRequestHostedPropertyValuePayload value =
                BitbucketUpdatePullRequestHostedPropertyValuePayloadBuilder.builder(
                                PropertiesCatalogFixtures.updatePullRequestHostedPropertyValuePayload())
                        .attributes(source)
                        .build();

        source.clear();

        assertThat(value.attributes()).isEqualTo(List.of(BitbucketApplicationPropertyAttribute.PUBLIC));
    }

    @Test
    void constructor_shouldKeepANullValue_whenAdditionalPropertiesHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final BitbucketUpdatePullRequestHostedPropertyValuePayload value =
                BitbucketUpdatePullRequestHostedPropertyValuePayloadBuilder.builder(
                                PropertiesCatalogFixtures.updatePullRequestHostedPropertyValuePayload())
                        .additionalProperties(values)
                        .build();

        assertThat(value.additionalProperties()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyAdditionalProperties_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final BitbucketUpdatePullRequestHostedPropertyValuePayload value =
                BitbucketUpdatePullRequestHostedPropertyValuePayloadBuilder.builder(
                                PropertiesCatalogFixtures.updatePullRequestHostedPropertyValuePayload())
                        .additionalProperties(source)
                        .build();

        source.clear();
        nested.clear();

        assertThat(value.additionalProperties()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketUpdatePullRequestHostedPropertyValuePayload value =
                BitbucketUpdatePullRequestHostedPropertyValuePayloadBuilder.builder(
                                PropertiesCatalogFixtures.updatePullRequestHostedPropertyValuePayload())
                        .additionalProperties(null)
                        .build();

        assertThat(value.additionalProperties()).isEmpty();
    }

    @Test
    void constructor_shouldRefuseANamedKey_whenAdditionalPropertiesHoldsAttributes() {
        final BitbucketUpdatePullRequestHostedPropertyValuePayloadBuilder builder =
                BitbucketUpdatePullRequestHostedPropertyValuePayloadBuilder.builder(
                                PropertiesCatalogFixtures.updatePullRequestHostedPropertyValuePayload())
                        .additionalProperties(Map.of("_attributes", "value"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("_attributes");
    }
}
