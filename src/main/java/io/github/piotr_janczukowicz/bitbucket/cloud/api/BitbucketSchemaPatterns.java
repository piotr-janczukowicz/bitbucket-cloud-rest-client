package io.github.piotr_janczukowicz.bitbucket.cloud.api;

import java.util.regex.Pattern;

/**
 * Shared string patterns of the OpenAPI description, generated: every regex a record guard uses and every regex the
 * project pins. The regex text is copied from the description, with a bare {@code [0-9]} written as {@code \d}, which
 * matches the same characters, and with Java string escaping added.
 */
public final class BitbucketSchemaPatterns {

    /**
     * Used by:
     *
     * <ul>
     *   <li>{@code common.BitbucketCommit.hash}
     *   <li>{@code common.BitbucketPullRequestEndpointCommit.hash}
     *   <li>{@code common.BitbucketPullRequestMergeCommit.hash}
     *   <li>{@code common.BitbucketSnippetCommit.hash}
     * </ul>
     */
    public static final Pattern HASH = Pattern.compile("[0-9a-f]{7,}?");

    private BitbucketSchemaPatterns() {
        throw new UnsupportedOperationException("Utility class");
    }
}
