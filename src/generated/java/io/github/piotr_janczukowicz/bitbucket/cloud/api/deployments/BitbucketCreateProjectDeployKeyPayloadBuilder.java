package io.github.piotr_janczukowicz.bitbucket.cloud.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketAccount;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketProject;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketCreateProjectDeployKeyPayloadBuilder {

    private String type;
    private String key;
    private BitbucketProject project;
    private String comment;
    private String label;
    private Instant addedOn;
    private OptionalNull<Instant> lastUsed;
    private BitbucketProjectDeployKeyLinks links;
    private BitbucketAccount createdBy;
    private Long id;
    private Map<String, Object> additionalProperties;

    private BitbucketCreateProjectDeployKeyPayloadBuilder() {}

    public static BitbucketCreateProjectDeployKeyPayloadBuilder builder() {
        return new BitbucketCreateProjectDeployKeyPayloadBuilder();
    }

    public static BitbucketCreateProjectDeployKeyPayloadBuilder builder(final BitbucketCreateProjectDeployKeyPayload from) {
        return new BitbucketCreateProjectDeployKeyPayloadBuilder()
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

    public BitbucketCreateProjectDeployKeyPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketCreateProjectDeployKeyPayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public BitbucketCreateProjectDeployKeyPayloadBuilder project(final BitbucketProject project) {
        this.project = project;
        return this;
    }

    public BitbucketCreateProjectDeployKeyPayloadBuilder comment(final String comment) {
        this.comment = comment;
        return this;
    }

    public BitbucketCreateProjectDeployKeyPayloadBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public BitbucketCreateProjectDeployKeyPayloadBuilder addedOn(final Instant addedOn) {
        this.addedOn = addedOn;
        return this;
    }

    public BitbucketCreateProjectDeployKeyPayloadBuilder lastUsed(final OptionalNull<Instant> lastUsed) {
        this.lastUsed = lastUsed;
        return this;
    }

    public BitbucketCreateProjectDeployKeyPayloadBuilder links(final BitbucketProjectDeployKeyLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketCreateProjectDeployKeyPayloadBuilder createdBy(final BitbucketAccount createdBy) {
        this.createdBy = createdBy;
        return this;
    }

    public BitbucketCreateProjectDeployKeyPayloadBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public BitbucketCreateProjectDeployKeyPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCreateProjectDeployKeyPayload build() {
        return new BitbucketCreateProjectDeployKeyPayload(type, key, project, comment, label, addedOn, lastUsed, links, createdBy, id, additionalProperties);
    }
}
