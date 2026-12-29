package io.github.piotr_janczukowicz.bitbucket.cloud.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class BitbucketCurrentUserPermissionCheckBuilder {

    private BitbucketCurrentUserPermissionCheckType type;
    private BitbucketCurrentUserPermissionCheckStatus status;
    private boolean required;
    private boolean blocking;
    private Map<String, Object> additionalProperties;

    private BitbucketCurrentUserPermissionCheckBuilder() {}

    public static BitbucketCurrentUserPermissionCheckBuilder builder() {
        return new BitbucketCurrentUserPermissionCheckBuilder();
    }

    public static BitbucketCurrentUserPermissionCheckBuilder builder(final BitbucketCurrentUserPermissionCheck from) {
        return new BitbucketCurrentUserPermissionCheckBuilder()
                .type(from.type())
                .status(from.status())
                .required(from.required())
                .blocking(from.blocking())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketCurrentUserPermissionCheckBuilder type(final BitbucketCurrentUserPermissionCheckType type) {
        this.type = type;
        return this;
    }

    public BitbucketCurrentUserPermissionCheckBuilder status(final BitbucketCurrentUserPermissionCheckStatus status) {
        this.status = status;
        return this;
    }

    public BitbucketCurrentUserPermissionCheckBuilder required(final boolean required) {
        this.required = required;
        return this;
    }

    public BitbucketCurrentUserPermissionCheckBuilder blocking(final boolean blocking) {
        this.blocking = blocking;
        return this;
    }

    public BitbucketCurrentUserPermissionCheckBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketCurrentUserPermissionCheck build() {
        return new BitbucketCurrentUserPermissionCheck(type, status, required, blocking, additionalProperties);
    }
}
