package io.github.piotr_janczukowicz.bitbucket.cloud.api;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketClient;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketClients;
import io.github.piotr_janczukowicz.bitbucket.test.BitbucketApiTestClients;
import io.github.piotr_janczukowicz.http.client.authentication.AuthenticationProviders;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class BitbucketTest {

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new Bitbucket(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void accessors_shouldReturnTheSameApi_whenAskedTwice() {
        final BitbucketCaller caller = BitbucketApiTestClients.caller(HttpTransportMocks.mock());
        final Bitbucket target = new Bitbucket(caller);

        final List<Object> first = List.of(
                target.addon(),
                target.branchingModel(),
                target.branchRestrictions(),
                target.commits(),
                target.commitStatuses(),
                target.deployments(),
                target.downloads(),
                target.generic(),
                target.gpg(),
                target.mergeQueues(),
                target.pipelines(),
                target.projects(),
                target.properties(),
                target.pullRequests(),
                target.refs(),
                target.reports(),
                target.repositories(),
                target.snippets(),
                target.source(),
                target.ssh(),
                target.users(),
                target.webhooks(),
                target.workspaces());
        final List<Object> second = List.of(
                target.addon(),
                target.branchingModel(),
                target.branchRestrictions(),
                target.commits(),
                target.commitStatuses(),
                target.deployments(),
                target.downloads(),
                target.generic(),
                target.gpg(),
                target.mergeQueues(),
                target.pipelines(),
                target.projects(),
                target.properties(),
                target.pullRequests(),
                target.refs(),
                target.reports(),
                target.repositories(),
                target.snippets(),
                target.source(),
                target.ssh(),
                target.users(),
                target.webhooks(),
                target.workspaces());

        assertThat(second)
                .usingElementComparator((left, right) -> left == right ? 0 : 1)
                .containsExactlyElementsOf(first);
    }

    @Test
    void of_shouldCreateTheFacade_whenAClientIsGiven() {
        final BitbucketClient client = BitbucketClients.create(AuthenticationProviders.none(), "bitbucket-test/1.0");

        final Bitbucket created = Bitbucket.of(client);
        client.close();

        assertThat(created).isNotNull();
    }
}
