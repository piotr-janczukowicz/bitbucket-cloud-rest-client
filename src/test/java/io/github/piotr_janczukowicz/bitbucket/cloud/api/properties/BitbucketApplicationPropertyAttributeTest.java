package io.github.piotr_janczukowicz.bitbucket.cloud.api.properties;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketApplicationPropertyAttributeTest
        extends AbstractOpenStringEnumTest<BitbucketApplicationPropertyAttribute> {

    BitbucketApplicationPropertyAttributeTest() {
        super(
                BitbucketApplicationPropertyAttribute.class,
                BitbucketApplicationPropertyAttribute::of,
                BitbucketApplicationPropertyAttribute::value,
                "unknown-value",
                BitbucketApplicationPropertyAttribute.UNRECOGNIZED);
    }
}
