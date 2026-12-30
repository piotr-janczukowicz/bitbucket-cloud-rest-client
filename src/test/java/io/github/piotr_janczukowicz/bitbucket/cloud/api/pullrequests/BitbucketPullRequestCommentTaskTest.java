package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class BitbucketPullRequestCommentTaskTest {

    private static BitbucketPullRequestCommentTaskBuilder valid() {
        return BitbucketPullRequestCommentTaskBuilder.builder(PullRequestsCatalogFixtures.pullRequestCommentTask());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("createdOn", valid().createdOn(null)),
                Arguments.of("updatedOn", valid().updatedOn(null)),
                Arguments.of("state", valid().state(null)),
                Arguments.of("content", valid().content(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final BitbucketPullRequestCommentTaskBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
