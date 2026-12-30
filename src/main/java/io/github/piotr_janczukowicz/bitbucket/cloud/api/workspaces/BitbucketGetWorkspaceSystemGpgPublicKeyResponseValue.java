package io.github.piotr_janczukowicz.bitbucket.cloud.api.workspaces;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketGetWorkspaceSystemGpgPublicKeyResponseValue(
        @Nullable String type,
        @Nullable String key,
        @Nullable String fingerprint,
        @Nullable Instant createdOn,
        @Nullable Instant expiresOn) {}
