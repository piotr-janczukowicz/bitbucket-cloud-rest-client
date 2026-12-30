package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketPipelineScheduleExecutionUnknownTest {

    @Test
    void toString_shouldNameTheKeysAndNoValue_whenTheBodyHoldsValues() {
        final BitbucketPipelineScheduleExecutionUnknown unknown =
                new BitbucketPipelineScheduleExecutionUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString()).isEqualTo("BitbucketPipelineScheduleExecutionUnknown[propertyKeys=[key]]");
    }
}
