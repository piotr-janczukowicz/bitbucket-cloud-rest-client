package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketCreatePullRequestTaskPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenContentIsNull() {
        final BitbucketCreatePullRequestTaskPayloadBuilder builder =
                BitbucketCreatePullRequestTaskPayloadBuilder.builder(
                                PullRequestsCatalogFixtures.createPullRequestTaskPayload())
                        .content(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("content");
    }
}
