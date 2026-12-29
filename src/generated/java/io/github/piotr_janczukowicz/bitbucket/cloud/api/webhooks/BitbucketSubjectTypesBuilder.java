package io.github.piotr_janczukowicz.bitbucket.cloud.api.webhooks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class BitbucketSubjectTypesBuilder {

    private BitbucketSubjectTypesRepository repository;
    private BitbucketSubjectTypesWorkspace workspace;

    private BitbucketSubjectTypesBuilder() {}

    public static BitbucketSubjectTypesBuilder builder() {
        return new BitbucketSubjectTypesBuilder();
    }

    public static BitbucketSubjectTypesBuilder builder(final BitbucketSubjectTypes from) {
        return new BitbucketSubjectTypesBuilder()
                .repository(from.repository())
                .workspace(from.workspace());
    }

    public BitbucketSubjectTypesBuilder repository(final BitbucketSubjectTypesRepository repository) {
        this.repository = repository;
        return this;
    }

    public BitbucketSubjectTypesBuilder workspace(final BitbucketSubjectTypesWorkspace workspace) {
        this.workspace = workspace;
        return this;
    }

    public BitbucketSubjectTypes build() {
        return new BitbucketSubjectTypes(repository, workspace);
    }
}
