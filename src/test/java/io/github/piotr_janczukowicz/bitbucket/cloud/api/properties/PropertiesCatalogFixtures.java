package io.github.piotr_janczukowicz.bitbucket.cloud.api.properties;

import java.util.List;
import java.util.Map;

public final class PropertiesCatalogFixtures {

    private PropertiesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static BitbucketApplicationProperty applicationProperty() {
        return BitbucketApplicationPropertyBuilder.builder()
                .attributes(List.of(BitbucketApplicationPropertyAttribute.PUBLIC))
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketUpdateCommitHostedPropertyValuePayload updateCommitHostedPropertyValuePayload() {
        return BitbucketUpdateCommitHostedPropertyValuePayloadBuilder.builder()
                .attributes(List.of(BitbucketApplicationPropertyAttribute.PUBLIC))
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketUpdatePullRequestHostedPropertyValuePayload updatePullRequestHostedPropertyValuePayload() {
        return BitbucketUpdatePullRequestHostedPropertyValuePayloadBuilder.builder()
                .attributes(List.of(BitbucketApplicationPropertyAttribute.PUBLIC))
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketUpdateRepositoryHostedPropertyValuePayload updateRepositoryHostedPropertyValuePayload() {
        return BitbucketUpdateRepositoryHostedPropertyValuePayloadBuilder.builder()
                .attributes(List.of(BitbucketApplicationPropertyAttribute.PUBLIC))
                .additionalProperties(Map.of())
                .build();
    }

    public static BitbucketUpdateUserHostedPropertyValuePayload updateUserHostedPropertyValuePayload() {
        return BitbucketUpdateUserHostedPropertyValuePayloadBuilder.builder()
                .attributes(List.of(BitbucketApplicationPropertyAttribute.PUBLIC))
                .additionalProperties(Map.of())
                .build();
    }
}
