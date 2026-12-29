package io.github.piotr_janczukowicz.bitbucket.cloud.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketPipelineImageBuilder {

    private String name;
    private String username;
    private String password;
    private String email;

    private BitbucketPipelineImageBuilder() {}

    public static BitbucketPipelineImageBuilder builder() {
        return new BitbucketPipelineImageBuilder();
    }

    public static BitbucketPipelineImageBuilder builder(final BitbucketPipelineImage from) {
        return new BitbucketPipelineImageBuilder()
                .name(from.name())
                .username(from.username())
                .password(from.password())
                .email(from.email());
    }

    public BitbucketPipelineImageBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public BitbucketPipelineImageBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public BitbucketPipelineImageBuilder password(final String password) {
        this.password = password;
        return this;
    }

    public BitbucketPipelineImageBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public BitbucketPipelineImage build() {
        return new BitbucketPipelineImage(name, username, password, email);
    }
}
