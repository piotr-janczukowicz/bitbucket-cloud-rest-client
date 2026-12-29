package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketMergeQueueReferenceTypeTest extends AbstractOpenStringEnumTest<BitbucketMergeQueueReferenceType> {

    BitbucketMergeQueueReferenceTypeTest() {
        super(
                BitbucketMergeQueueReferenceType.class,
                BitbucketMergeQueueReferenceType::of,
                BitbucketMergeQueueReferenceType::value,
                "unknown-value",
                BitbucketMergeQueueReferenceType.UNRECOGNIZED);
    }
}
