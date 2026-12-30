package io.github.piotr_janczukowicz.bitbucket.cloud.api.webhooks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class BitbucketListHookEventsForResourceSubjectTypeTest
        extends AbstractClosedStringEnumTest<BitbucketListHookEventsForResourceSubjectType> {

    BitbucketListHookEventsForResourceSubjectTypeTest() {
        super(
                BitbucketListHookEventsForResourceSubjectType.class,
                BitbucketListHookEventsForResourceSubjectType::of,
                BitbucketListHookEventsForResourceSubjectType::value,
                "unknown-value");
    }
}
