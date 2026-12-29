package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPipelineStateUnknownTest {

    @Test
    void toString_shouldNameTheKeysAndNoValue_whenTheBodyHoldsValues() {
        final BitbucketPipelineStateUnknown unknown = new BitbucketPipelineStateUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString()).isEqualTo("BitbucketPipelineStateUnknown[propertyKeys=[key]]");
    }
}
