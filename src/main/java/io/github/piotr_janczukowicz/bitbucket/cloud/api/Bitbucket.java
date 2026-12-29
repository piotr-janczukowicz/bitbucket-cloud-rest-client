package io.github.piotr_janczukowicz.bitbucket.cloud.api;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.bitbucket.client.BitbucketCaller;
import io.github.piotr_janczukowicz.bitbucket.client.BitbucketClient;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.addon.BitbucketAddonApi;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel.BitbucketBranchingModelApi;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.branchrestrictions.BitbucketBranchRestrictionsApi;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.commits.BitbucketCommitsApi;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.commitstatuses.BitbucketCommitStatusesApi;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments.BitbucketDeploymentsApi;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.downloads.BitbucketDownloadsApi;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.generic.BitbucketGenericApi;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.gpg.BitbucketGpgApi;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.mergequeues.BitbucketMergeQueuesApi;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines.BitbucketPipelinesApi;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.projects.BitbucketProjectsApi;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.properties.BitbucketPropertiesApi;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests.BitbucketPullRequestsApi;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.refs.BitbucketRefsApi;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.reports.BitbucketReportsApi;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories.BitbucketRepositoriesApi;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.snippets.BitbucketSnippetsApi;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.source.BitbucketSourceApi;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.ssh.BitbucketSshApi;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.users.BitbucketUsersApi;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.webhooks.BitbucketWebhooksApi;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces.BitbucketWorkspacesApi;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class Bitbucket {

    private final LazyValue<BitbucketAddonApi> addon;
    private final LazyValue<BitbucketBranchingModelApi> branchingModel;
    private final LazyValue<BitbucketBranchRestrictionsApi> branchRestrictions;
    private final LazyValue<BitbucketCommitsApi> commits;
    private final LazyValue<BitbucketCommitStatusesApi> commitStatuses;
    private final LazyValue<BitbucketDeploymentsApi> deployments;
    private final LazyValue<BitbucketDownloadsApi> downloads;
    private final LazyValue<BitbucketGenericApi> generic;
    private final LazyValue<BitbucketGpgApi> gpg;
    private final LazyValue<BitbucketMergeQueuesApi> mergeQueues;
    private final LazyValue<BitbucketPipelinesApi> pipelines;
    private final LazyValue<BitbucketProjectsApi> projects;
    private final LazyValue<BitbucketPropertiesApi> properties;
    private final LazyValue<BitbucketPullRequestsApi> pullRequests;
    private final LazyValue<BitbucketRefsApi> refs;
    private final LazyValue<BitbucketReportsApi> reports;
    private final LazyValue<BitbucketRepositoriesApi> repositories;
    private final LazyValue<BitbucketSnippetsApi> snippets;
    private final LazyValue<BitbucketSourceApi> source;
    private final LazyValue<BitbucketSshApi> ssh;
    private final LazyValue<BitbucketUsersApi> users;
    private final LazyValue<BitbucketWebhooksApi> webhooks;
    private final LazyValue<BitbucketWorkspacesApi> workspaces;

    public Bitbucket(final BitbucketCaller caller) {
        requireNonNull(caller, "caller");
        this.addon = new LazyValue<>(() -> new BitbucketAddonApi(caller));
        this.branchingModel = new LazyValue<>(() -> new BitbucketBranchingModelApi(caller));
        this.branchRestrictions = new LazyValue<>(() -> new BitbucketBranchRestrictionsApi(caller));
        this.commits = new LazyValue<>(() -> new BitbucketCommitsApi(caller));
        this.commitStatuses = new LazyValue<>(() -> new BitbucketCommitStatusesApi(caller));
        this.deployments = new LazyValue<>(() -> new BitbucketDeploymentsApi(caller));
        this.downloads = new LazyValue<>(() -> new BitbucketDownloadsApi(caller));
        this.generic = new LazyValue<>(() -> new BitbucketGenericApi(caller));
        this.gpg = new LazyValue<>(() -> new BitbucketGpgApi(caller));
        this.mergeQueues = new LazyValue<>(() -> new BitbucketMergeQueuesApi(caller));
        this.pipelines = new LazyValue<>(() -> new BitbucketPipelinesApi(caller));
        this.projects = new LazyValue<>(() -> new BitbucketProjectsApi(caller));
        this.properties = new LazyValue<>(() -> new BitbucketPropertiesApi(caller));
        this.pullRequests = new LazyValue<>(() -> new BitbucketPullRequestsApi(caller));
        this.refs = new LazyValue<>(() -> new BitbucketRefsApi(caller));
        this.reports = new LazyValue<>(() -> new BitbucketReportsApi(caller));
        this.repositories = new LazyValue<>(() -> new BitbucketRepositoriesApi(caller));
        this.snippets = new LazyValue<>(() -> new BitbucketSnippetsApi(caller));
        this.source = new LazyValue<>(() -> new BitbucketSourceApi(caller));
        this.ssh = new LazyValue<>(() -> new BitbucketSshApi(caller));
        this.users = new LazyValue<>(() -> new BitbucketUsersApi(caller));
        this.webhooks = new LazyValue<>(() -> new BitbucketWebhooksApi(caller));
        this.workspaces = new LazyValue<>(() -> new BitbucketWorkspacesApi(caller));
    }

    public static Bitbucket of(final BitbucketClient client) {
        return new Bitbucket(BitbucketCaller.of(client));
    }

    public BitbucketAddonApi addon() {
        return addon.get();
    }

    public BitbucketBranchingModelApi branchingModel() {
        return branchingModel.get();
    }

    public BitbucketBranchRestrictionsApi branchRestrictions() {
        return branchRestrictions.get();
    }

    public BitbucketCommitsApi commits() {
        return commits.get();
    }

    public BitbucketCommitStatusesApi commitStatuses() {
        return commitStatuses.get();
    }

    public BitbucketDeploymentsApi deployments() {
        return deployments.get();
    }

    public BitbucketDownloadsApi downloads() {
        return downloads.get();
    }

    public BitbucketGenericApi generic() {
        return generic.get();
    }

    public BitbucketGpgApi gpg() {
        return gpg.get();
    }

    public BitbucketMergeQueuesApi mergeQueues() {
        return mergeQueues.get();
    }

    public BitbucketPipelinesApi pipelines() {
        return pipelines.get();
    }

    public BitbucketProjectsApi projects() {
        return projects.get();
    }

    public BitbucketPropertiesApi properties() {
        return properties.get();
    }

    public BitbucketPullRequestsApi pullRequests() {
        return pullRequests.get();
    }

    public BitbucketRefsApi refs() {
        return refs.get();
    }

    public BitbucketReportsApi reports() {
        return reports.get();
    }

    public BitbucketRepositoriesApi repositories() {
        return repositories.get();
    }

    public BitbucketSnippetsApi snippets() {
        return snippets.get();
    }

    public BitbucketSourceApi source() {
        return source.get();
    }

    public BitbucketSshApi ssh() {
        return ssh.get();
    }

    public BitbucketUsersApi users() {
        return users.get();
    }

    public BitbucketWebhooksApi webhooks() {
        return webhooks.get();
    }

    public BitbucketWorkspacesApi workspaces() {
        return workspaces.get();
    }
}
