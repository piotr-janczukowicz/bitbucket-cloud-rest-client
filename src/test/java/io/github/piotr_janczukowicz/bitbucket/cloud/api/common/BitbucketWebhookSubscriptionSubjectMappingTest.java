package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.bitbucket.test.BaseMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class BitbucketWebhookSubscriptionSubjectMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final BitbucketWebhookSubscriptionSubject decoded =
                decode("webhook-subscription-subject-unknown.json", BitbucketWebhookSubscriptionSubject.class);

        assertThat(decoded).isInstanceOf(BitbucketWebhookSubscriptionSubjectUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("webhook-subscription-subject-unknown.json", BitbucketWebhookSubscriptionSubject.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded =
                decodeText("{\"items\":[" + tree("webhook-subscription-subject-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(BitbucketWebhookSubscriptionSubjectUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("webhook-subscription-subject-unknown.json"));
    }

    private record ListOf(List<BitbucketWebhookSubscriptionSubject> items) {}
}
