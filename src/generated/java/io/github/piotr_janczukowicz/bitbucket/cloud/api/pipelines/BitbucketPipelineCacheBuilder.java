package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketPipelineCacheBuilder {

    private String type;
    private String uuid;
    private String pipelineUuid;
    private String stepUuid;
    private String name;
    private String keyHash;
    private String path;
    private Long fileSizeBytes;
    private Instant createdOn;
    private Map<String, Object> additionalProperties;

    private BitbucketPipelineCacheBuilder() {}

    public static BitbucketPipelineCacheBuilder builder() {
        return new BitbucketPipelineCacheBuilder();
    }

    public static BitbucketPipelineCacheBuilder builder(final BitbucketPipelineCache from) {
        return new BitbucketPipelineCacheBuilder()
                .type(from.type())
                .uuid(from.uuid())
                .pipelineUuid(from.pipelineUuid())
                .stepUuid(from.stepUuid())
                .name(from.name())
                .keyHash(from.keyHash())
                .path(from.path())
                .fileSizeBytes(from.fileSizeBytes())
                .createdOn(from.createdOn())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketPipelineCacheBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketPipelineCacheBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketPipelineCacheBuilder pipelineUuid(final String pipelineUuid) {
        this.pipelineUuid = pipelineUuid;
        return this;
    }

    public BitbucketPipelineCacheBuilder stepUuid(final String stepUuid) {
        this.stepUuid = stepUuid;
        return this;
    }

    public BitbucketPipelineCacheBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketPipelineCacheBuilder keyHash(final String keyHash) {
        this.keyHash = keyHash;
        return this;
    }

    public BitbucketPipelineCacheBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public BitbucketPipelineCacheBuilder fileSizeBytes(final Long fileSizeBytes) {
        this.fileSizeBytes = fileSizeBytes;
        return this;
    }

    public BitbucketPipelineCacheBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketPipelineCacheBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketPipelineCache build() {
        return new BitbucketPipelineCache(type, uuid, pipelineUuid, stepUuid, name, keyHash, path, fileSizeBytes, createdOn, additionalProperties);
    }
}
