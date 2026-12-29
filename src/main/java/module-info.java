module io.github.piotr_janczukowicz.bitbucketcloudrestclient {
    requires transitive io.github.piotr_janczukowicz.bitbucketclient;
    requires org.jspecify;
    requires static java.compiler;

    exports io.github.piotr_janczukowicz.bitbucket.cloud.api.generic;

    // generated:exports begin
    exports io.github.piotr_janczukowicz.bitbucket.cloud.api;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.api.addon;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.api.branchrestrictions;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.api.commits;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.api.commitstatuses;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.api.common;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.api.downloads;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.api.gpg;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.api.mergequeues;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.api.projects;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.api.properties;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.api.refs;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.api.reports;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.api.snippets;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.api.source;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.api.ssh;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.api.users;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.api.webhooks;
    exports io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

    opens io.github.piotr_janczukowicz.bitbucket.cloud.api.addon to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.api.branchingmodel to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.api.branchrestrictions to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.api.commits to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.api.commitstatuses to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.api.common to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.api.gpg to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.api.mergequeues to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.api.projects to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.api.properties to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.api.refs to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.api.reports to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.api.repositories to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.api.snippets to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.api.source to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.api.ssh to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.api.webhooks to
            tools.jackson.databind,
            common.util;
    opens io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces to
            tools.jackson.databind,
            common.util;
// generated:exports end
}
