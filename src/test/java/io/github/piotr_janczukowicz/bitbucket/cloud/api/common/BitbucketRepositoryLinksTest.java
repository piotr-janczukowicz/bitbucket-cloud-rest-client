package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketRepositoryLinksTest {

    @Test
    void constructor_shouldCopyCloneValue_whenSourceChanges() {
        final List<BitbucketRepositoryLinksClone> source =
                new ArrayList<>(List.of(CommonCatalogFixtures.repositoryLinksClone()));
        final BitbucketRepositoryLinks value = BitbucketRepositoryLinksBuilder.builder(
                        CommonCatalogFixtures.repositoryLinks())
                .cloneValue(source)
                .build();

        source.clear();

        assertThat(value.cloneValue()).isEqualTo(List.of(CommonCatalogFixtures.repositoryLinksClone()));
    }
}
