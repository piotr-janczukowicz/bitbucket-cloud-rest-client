package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class BitbucketRepositoryLinksBuilder {

    private BitbucketRepositoryLinksSelf self;
    private BitbucketRepositoryLinksHtml html;
    private BitbucketRepositoryLinksAvatar avatar;
    private BitbucketRepositoryLinksPullRequests pullrequests;
    private BitbucketRepositoryLinksCommits commits;
    private BitbucketRepositoryLinksForks forks;
    private BitbucketRepositoryLinksWatchers watchers;
    private BitbucketRepositoryLinksDownloads downloads;
    private List<BitbucketRepositoryLinksClone> cloneValue;
    private BitbucketRepositoryLinksHooks hooks;

    private BitbucketRepositoryLinksBuilder() {}

    public static BitbucketRepositoryLinksBuilder builder() {
        return new BitbucketRepositoryLinksBuilder();
    }

    public static BitbucketRepositoryLinksBuilder builder(final BitbucketRepositoryLinks from) {
        return new BitbucketRepositoryLinksBuilder()
                .self(from.self())
                .html(from.html())
                .avatar(from.avatar())
                .pullrequests(from.pullrequests())
                .commits(from.commits())
                .forks(from.forks())
                .watchers(from.watchers())
                .downloads(from.downloads())
                .cloneValue(from.cloneValue())
                .hooks(from.hooks());
    }

    public BitbucketRepositoryLinksBuilder self(final BitbucketRepositoryLinksSelf self) {
        this.self = self;
        return this;
    }

    public BitbucketRepositoryLinksBuilder html(final BitbucketRepositoryLinksHtml html) {
        this.html = html;
        return this;
    }

    public BitbucketRepositoryLinksBuilder avatar(final BitbucketRepositoryLinksAvatar avatar) {
        this.avatar = avatar;
        return this;
    }

    public BitbucketRepositoryLinksBuilder pullrequests(final BitbucketRepositoryLinksPullRequests pullrequests) {
        this.pullrequests = pullrequests;
        return this;
    }

    public BitbucketRepositoryLinksBuilder commits(final BitbucketRepositoryLinksCommits commits) {
        this.commits = commits;
        return this;
    }

    public BitbucketRepositoryLinksBuilder forks(final BitbucketRepositoryLinksForks forks) {
        this.forks = forks;
        return this;
    }

    public BitbucketRepositoryLinksBuilder watchers(final BitbucketRepositoryLinksWatchers watchers) {
        this.watchers = watchers;
        return this;
    }

    public BitbucketRepositoryLinksBuilder downloads(final BitbucketRepositoryLinksDownloads downloads) {
        this.downloads = downloads;
        return this;
    }

    public BitbucketRepositoryLinksBuilder cloneValue(final List<BitbucketRepositoryLinksClone> cloneValue) {
        this.cloneValue = cloneValue;
        return this;
    }

    public BitbucketRepositoryLinksBuilder hooks(final BitbucketRepositoryLinksHooks hooks) {
        this.hooks = hooks;
        return this;
    }

    public BitbucketRepositoryLinks build() {
        return new BitbucketRepositoryLinks(self, html, avatar, pullrequests, commits, forks, watchers, downloads, cloneValue, hooks);
    }
}
