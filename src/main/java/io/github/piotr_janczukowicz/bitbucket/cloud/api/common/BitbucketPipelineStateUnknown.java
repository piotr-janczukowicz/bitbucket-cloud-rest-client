package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;

@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record BitbucketPipelineStateUnknown(@JsonAnyGetter Map<String, Object> properties)
        implements BitbucketPipelineState {
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public BitbucketPipelineStateUnknown {
        requireNonNull(properties, "properties");
        properties = MapUtils.deepCopy(properties);
    }

    /**
     * Describes the branch by the keys of its properties, with no value, so that logging it does not write the body.
     *
     * @return the description
     */
    @Override
    public String toString() {
        return "BitbucketPipelineStateUnknown[propertyKeys=" + properties.keySet() + "]";
    }
}
