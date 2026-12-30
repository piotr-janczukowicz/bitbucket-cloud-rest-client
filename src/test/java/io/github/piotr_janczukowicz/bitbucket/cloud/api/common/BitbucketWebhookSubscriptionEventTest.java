package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketWebhookSubscriptionEventTest extends AbstractOpenStringEnumTest<BitbucketWebhookSubscriptionEvent> {

    BitbucketWebhookSubscriptionEventTest() {
        super(
                BitbucketWebhookSubscriptionEvent.class,
                BitbucketWebhookSubscriptionEvent::of,
                BitbucketWebhookSubscriptionEvent::value,
                "unknown-value",
                BitbucketWebhookSubscriptionEvent.UNRECOGNIZED);
    }
}
