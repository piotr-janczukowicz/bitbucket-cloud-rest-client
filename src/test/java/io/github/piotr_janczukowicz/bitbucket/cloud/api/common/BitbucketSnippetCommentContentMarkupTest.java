package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketSnippetCommentContentMarkupTest
        extends AbstractOpenStringEnumTest<BitbucketSnippetCommentContentMarkup> {

    BitbucketSnippetCommentContentMarkupTest() {
        super(
                BitbucketSnippetCommentContentMarkup.class,
                BitbucketSnippetCommentContentMarkup::of,
                BitbucketSnippetCommentContentMarkup::value,
                "unknown-value",
                BitbucketSnippetCommentContentMarkup.UNRECOGNIZED);
    }
}
