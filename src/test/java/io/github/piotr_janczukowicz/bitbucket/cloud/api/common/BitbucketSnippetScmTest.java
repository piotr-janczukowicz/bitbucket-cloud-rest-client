package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketSnippetScmTest extends AbstractOpenStringEnumTest<BitbucketSnippetScm> {

    BitbucketSnippetScmTest() {
        super(
                BitbucketSnippetScm.class,
                BitbucketSnippetScm::of,
                BitbucketSnippetScm::value,
                "unknown-value",
                BitbucketSnippetScm.UNRECOGNIZED);
    }
}
