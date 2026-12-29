package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketUserBuilder {

    private String type;
    private BitbucketUserLinks links;
    private Instant createdOn;
    private String displayName;
    private String uuid;
    private String accountId;
    private String accountStatus;
    private Boolean has2faEnabled;
    private String nickname;
    private Boolean isStaff;
    private Map<String, Object> additionalProperties;

    private BitbucketUserBuilder() {}

    public static BitbucketUserBuilder builder() {
        return new BitbucketUserBuilder();
    }

    public static BitbucketUserBuilder builder(final BitbucketUser from) {
        return new BitbucketUserBuilder()
                .type(from.type())
                .links(from.links())
                .createdOn(from.createdOn())
                .displayName(from.displayName())
                .uuid(from.uuid())
                .accountId(from.accountId())
                .accountStatus(from.accountStatus())
                .has2faEnabled(from.has2faEnabled())
                .nickname(from.nickname())
                .isStaff(from.isStaff())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketUserBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketUserBuilder links(final BitbucketUserLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketUserBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketUserBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public BitbucketUserBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketUserBuilder accountId(final String accountId) {
        this.accountId = accountId;
        return this;
    }

    public BitbucketUserBuilder accountStatus(final String accountStatus) {
        this.accountStatus = accountStatus;
        return this;
    }

    public BitbucketUserBuilder has2faEnabled(final Boolean has2faEnabled) {
        this.has2faEnabled = has2faEnabled;
        return this;
    }

    public BitbucketUserBuilder nickname(final String nickname) {
        this.nickname = nickname;
        return this;
    }

    public BitbucketUserBuilder isStaff(final Boolean isStaff) {
        this.isStaff = isStaff;
        return this;
    }

    public BitbucketUserBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketUser build() {
        return new BitbucketUser(type, links, createdOn, displayName, uuid, accountId, accountStatus, has2faEnabled, nickname, isStaff, additionalProperties);
    }
}
