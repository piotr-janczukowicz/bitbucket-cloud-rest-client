package io.github.piotr_janczukowicz.bitbucket.cloud.api.ssh;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketSshAccountKeyLinksSelf(
        @Nullable String href, @Nullable String name) {}
