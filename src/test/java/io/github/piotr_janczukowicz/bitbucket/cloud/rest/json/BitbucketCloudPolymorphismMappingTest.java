package io.github.piotr_janczukowicz.bitbucket.cloud.rest.json;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketBranch;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRef;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketRefUnknown;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketTag;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.refs.BitbucketPaginatedRefs;
import io.github.piotr_janczukowicz.bitbucket.test.BaseMappingTest;
import org.junit.jupiter.api.Test;

class BitbucketCloudPolymorphismMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldGiveEachSubtype_whenARefPageHoldsABranchAndATag() {
        final BitbucketPaginatedRefs page = decodeText(
                "{\"values\":[{\"type\":\"branch\",\"name\":\"main\"},{\"type\":\"tag\",\"name\":\"v1\"}]}",
                BitbucketPaginatedRefs.class);

        assertThat(page.values())
                .satisfiesExactly(
                        first -> assertThat(first)
                                .isInstanceOfSatisfying(
                                        BitbucketBranch.class,
                                        branch -> assertThat(branch.name()).isEqualTo("main")),
                        second -> assertThat(second)
                                .isInstanceOfSatisfying(
                                        BitbucketTag.class,
                                        tag -> assertThat(tag.name()).isEqualTo("v1")));
    }

    @Test
    void decode_shouldGiveTheUnknownBranch_whenTheTypeIsNew() {
        final BitbucketRef decoded = decodeText("{\"type\":\"bookmark\",\"name\":\"x\"}", BitbucketRef.class);

        assertThat(decoded)
                .isInstanceOfSatisfying(
                        BitbucketRefUnknown.class,
                        unknown -> assertThat(unknown.properties()).containsEntry("name", "x"));
    }

    @Test
    void decode_shouldReadTheFlattenedAccount_whenTheTypeIsTeam() {
        final BitbucketAccount account = decodeText(
                "{\"type\":\"team\",\"uuid\":\"{u}\",\"display_name\":\"Core\",\"created_on\":\"2020-01-01T00:00:00+00:00\"}",
                BitbucketAccount.class);

        assertSoftly(softly -> {
            softly.assertThat(account.type()).isEqualTo("team");
            softly.assertThat(account.displayName()).isEqualTo("Core");
            softly.assertThat(account.createdOn()).hasToString("2020-01-01T00:00:00Z");
        });
    }
}
