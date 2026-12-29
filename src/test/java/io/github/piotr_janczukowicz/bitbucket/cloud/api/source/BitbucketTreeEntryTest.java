package io.github.piotr_janczukowicz.bitbucket.cloud.api.source;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketTreeEntryTest {

    @Test
    void constructor_shouldRefuseNull_whenTypeIsNull() {
        final BitbucketTreeEntryBuilder builder = BitbucketTreeEntryBuilder.builder(SourceCatalogFixtures.treeEntry())
                .type(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("type");
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketTreeEntry value = BitbucketTreeEntryBuilder.builder(SourceCatalogFixtures.treeEntry())
                .additionalProperties(null)
                .build();

        assertThat(value.additionalProperties()).isEmpty();
    }
}
