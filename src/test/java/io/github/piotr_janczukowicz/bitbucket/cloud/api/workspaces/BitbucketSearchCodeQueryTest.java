package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketSearchCodeQueryTest {

    @Test
    void constructor_shouldLeaveFiltersNull_whenFiltersIsNull() {
        final BitbucketSearchCodeQuery value = BitbucketSearchCodeQueryBuilder.builder(
                        WorkspacesCatalogFixtures.searchCodeQuery())
                .filters(null)
                .build();

        assertThat(value.filters()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenFiltersHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final BitbucketSearchCodeQuery value = BitbucketSearchCodeQueryBuilder.builder(
                        WorkspacesCatalogFixtures.searchCodeQuery())
                .filters(values)
                .build();

        assertThat(value.filters()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyFilters_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final BitbucketSearchCodeQuery value = BitbucketSearchCodeQueryBuilder.builder(
                        WorkspacesCatalogFixtures.searchCodeQuery())
                .filters(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.filters()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }
}
