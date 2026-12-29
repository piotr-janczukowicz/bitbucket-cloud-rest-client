package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketRepositoryLinks(
        @Nullable BitbucketRepositoryLinksSelf self,
        @Nullable BitbucketRepositoryLinksHtml html,
        @Nullable BitbucketRepositoryLinksAvatar avatar,
        @Nullable BitbucketRepositoryLinksPullRequests pullrequests,
        @Nullable BitbucketRepositoryLinksCommits commits,
        @Nullable BitbucketRepositoryLinksForks forks,
        @Nullable BitbucketRepositoryLinksWatchers watchers,
        @Nullable BitbucketRepositoryLinksDownloads downloads,
        @JsonProperty("clone") @Nullable List<BitbucketRepositoryLinksClone> cloneValue,
        @Nullable BitbucketRepositoryLinksHooks hooks) {
    public BitbucketRepositoryLinks {
        cloneValue = ListUtils.copy(cloneValue);
    }
}
