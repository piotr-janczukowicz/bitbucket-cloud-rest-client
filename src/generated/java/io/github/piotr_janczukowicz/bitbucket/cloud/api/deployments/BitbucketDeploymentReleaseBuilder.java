package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketCommit;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketDeploymentReleaseBuilder {

    private String type;
    private String uuid;
    private String name;
    private String url;
    private BitbucketCommit commit;
    private Instant createdOn;
    private Map<String, Object> additionalProperties;

    private BitbucketDeploymentReleaseBuilder() {}

    public static BitbucketDeploymentReleaseBuilder builder() {
        return new BitbucketDeploymentReleaseBuilder();
    }

    public static BitbucketDeploymentReleaseBuilder builder(final BitbucketDeploymentRelease from) {
        return new BitbucketDeploymentReleaseBuilder()
                .type(from.type())
                .uuid(from.uuid())
                .name(from.name())
                .url(from.url())
                .commit(from.commit())
                .createdOn(from.createdOn())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketDeploymentReleaseBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketDeploymentReleaseBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketDeploymentReleaseBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketDeploymentReleaseBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public BitbucketDeploymentReleaseBuilder commit(final BitbucketCommit commit) {
        this.commit = commit;
        return this;
    }

    public BitbucketDeploymentReleaseBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketDeploymentReleaseBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketDeploymentRelease build() {
        return new BitbucketDeploymentRelease(type, uuid, name, url, commit, createdOn, additionalProperties);
    }
}
