package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketSnippetCommitSummaryMarkupTest extends AbstractOpenStringEnumTest<BitbucketSnippetCommitSummaryMarkup> {

    BitbucketSnippetCommitSummaryMarkupTest() {
        super(
                BitbucketSnippetCommitSummaryMarkup.class,
                BitbucketSnippetCommitSummaryMarkup::of,
                BitbucketSnippetCommitSummaryMarkup::value,
                "unknown-value",
                BitbucketSnippetCommitSummaryMarkup.UNRECOGNIZED);
    }
}
