package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class BitbucketCommitCommentContentMarkupTest extends AbstractOpenStringEnumTest<BitbucketCommitCommentContentMarkup> {

    BitbucketCommitCommentContentMarkupTest() {
        super(
                BitbucketCommitCommentContentMarkup.class,
                BitbucketCommitCommentContentMarkup::of,
                BitbucketCommitCommentContentMarkup::value,
                "unknown-value",
                BitbucketCommitCommentContentMarkup.UNRECOGNIZED);
    }
}
