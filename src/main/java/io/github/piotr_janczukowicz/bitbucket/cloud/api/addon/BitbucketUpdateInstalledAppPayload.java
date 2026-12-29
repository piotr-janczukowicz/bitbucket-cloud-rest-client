package io.github.piotr_janczukowicz.bitbucket.cloud.api.addon;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketUpdateInstalledAppPayload(
        @Nullable Map<String, Object> descriptor, @Nullable String descriptorUrl) {
    public BitbucketUpdateInstalledAppPayload {
        descriptor = MapUtils.deepCopy(descriptor);
    }
}
