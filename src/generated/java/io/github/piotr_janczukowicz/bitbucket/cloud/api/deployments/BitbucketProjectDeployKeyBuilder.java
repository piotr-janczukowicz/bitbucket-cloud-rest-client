package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketProject;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketProjectDeployKeyBuilder {

    private String type;
    private String key;
    private BitbucketProject project;
    private String comment;
    private String label;
    private Instant addedOn;
    private Instant lastUsed;
    private BitbucketProjectDeployKeyLinks links;
    private BitbucketAccount createdBy;
    private Long id;
    private Map<String, Object> additionalProperties;

    private BitbucketProjectDeployKeyBuilder() {}

    public static BitbucketProjectDeployKeyBuilder builder() {
        return new BitbucketProjectDeployKeyBuilder();
    }

    public static BitbucketProjectDeployKeyBuilder builder(final BitbucketProjectDeployKey from) {
        return new BitbucketProjectDeployKeyBuilder()
                .type(from.type())
                .key(from.key())
                .project(from.project())
                .comment(from.comment())
                .label(from.label())
                .addedOn(from.addedOn())
                .lastUsed(from.lastUsed())
                .links(from.links())
                .createdBy(from.createdBy())
                .id(from.id())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketProjectDeployKeyBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketProjectDeployKeyBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public BitbucketProjectDeployKeyBuilder project(final BitbucketProject project) {
        this.project = project;
        return this;
    }

    public BitbucketProjectDeployKeyBuilder comment(final String comment) {
        this.comment = comment;
        return this;
    }

    public BitbucketProjectDeployKeyBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public BitbucketProjectDeployKeyBuilder addedOn(final Instant addedOn) {
        this.addedOn = addedOn;
        return this;
    }

    public BitbucketProjectDeployKeyBuilder lastUsed(final Instant lastUsed) {
        this.lastUsed = lastUsed;
        return this;
    }

    public BitbucketProjectDeployKeyBuilder links(final BitbucketProjectDeployKeyLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketProjectDeployKeyBuilder createdBy(final BitbucketAccount createdBy) {
        this.createdBy = createdBy;
        return this;
    }

    public BitbucketProjectDeployKeyBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public BitbucketProjectDeployKeyBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketProjectDeployKey build() {
        return new BitbucketProjectDeployKey(type, key, project, comment, label, addedOn, lastUsed, links, createdBy, id, additionalProperties);
    }
}
