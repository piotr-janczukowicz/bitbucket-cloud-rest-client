package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketWebhookSubscriptionSubjectTypeTest
        extends AbstractOpenStringEnumTest<BitbucketWebhookSubscriptionSubjectType> {

    BitbucketWebhookSubscriptionSubjectTypeTest() {
        super(
                BitbucketWebhookSubscriptionSubjectType.class,
                BitbucketWebhookSubscriptionSubjectType::of,
                BitbucketWebhookSubscriptionSubjectType::value,
                "unknown-value",
                BitbucketWebhookSubscriptionSubjectType.UNRECOGNIZED);
    }
}
