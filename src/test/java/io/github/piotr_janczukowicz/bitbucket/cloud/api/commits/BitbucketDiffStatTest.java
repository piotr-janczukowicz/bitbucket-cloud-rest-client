package io.github.piotr_janczukowicz.bitbucket.cloud.api.commits;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketDiffStatTest {

    @Test
    void constructor_shouldRefuseNull_whenTypeIsNull() {
        final BitbucketDiffStatBuilder builder = BitbucketDiffStatBuilder.builder(CommitsCatalogFixtures.diffStat())
                .type(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("type");
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final BitbucketDiffStat value = BitbucketDiffStatBuilder.builder(CommitsCatalogFixtures.diffStat())
                .additionalProperties(null)
                .build();

        assertThat(value.additionalProperties()).isEmpty();
    }
}
