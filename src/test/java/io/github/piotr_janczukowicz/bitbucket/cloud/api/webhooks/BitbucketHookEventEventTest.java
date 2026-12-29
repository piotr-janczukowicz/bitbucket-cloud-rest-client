package io.github.piotr_janczukowicz.bitbucket.cloud.api.webhooks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketHookEventEventTest extends AbstractOpenStringEnumTest<BitbucketHookEventEvent> {

    BitbucketHookEventEventTest() {
        super(
                BitbucketHookEventEvent.class,
                BitbucketHookEventEvent::of,
                BitbucketHookEventEvent::value,
                "unknown-value",
                BitbucketHookEventEvent.UNRECOGNIZED);
    }
}
