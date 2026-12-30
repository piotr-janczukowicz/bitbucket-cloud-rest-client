package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketAccountBuilder {

    private String type;
    private BitbucketTeamLinks links;
    private Instant createdOn;
    private String displayName;
    private String uuid;
    private String accountId;
    private String accountStatus;
    private String kind;
    private Boolean has2faEnabled;
    private String nickname;
    private Boolean isStaff;
    private Map<String, Object> additionalProperties;

    private BitbucketAccountBuilder() {}

    public static BitbucketAccountBuilder builder() {
        return new BitbucketAccountBuilder();
    }

    public static BitbucketAccountBuilder builder(final BitbucketAccount from) {
        return new BitbucketAccountBuilder()
                .type(from.type())
                .links(from.links())
                .createdOn(from.createdOn())
                .displayName(from.displayName())
                .uuid(from.uuid())
                .accountId(from.accountId())
                .accountStatus(from.accountStatus())
                .kind(from.kind())
                .has2faEnabled(from.has2faEnabled())
                .nickname(from.nickname())
                .isStaff(from.isStaff())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketAccountBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketAccountBuilder links(final BitbucketTeamLinks links) {
        this.links = links;
        return this;
    }

    public BitbucketAccountBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public BitbucketAccountBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public BitbucketAccountBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public BitbucketAccountBuilder accountId(final String accountId) {
        this.accountId = accountId;
        return this;
    }

    public BitbucketAccountBuilder accountStatus(final String accountStatus) {
        this.accountStatus = accountStatus;
        return this;
    }

    public BitbucketAccountBuilder kind(final String kind) {
        this.kind = kind;
        return this;
    }

    public BitbucketAccountBuilder has2faEnabled(final Boolean has2faEnabled) {
        this.has2faEnabled = has2faEnabled;
        return this;
    }

    public BitbucketAccountBuilder nickname(final String nickname) {
        this.nickname = nickname;
        return this;
    }

    public BitbucketAccountBuilder isStaff(final Boolean isStaff) {
        this.isStaff = isStaff;
        return this;
    }

    public BitbucketAccountBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketAccount build() {
        return new BitbucketAccount(type, links, createdOn, displayName, uuid, accountId, accountStatus, kind, has2faEnabled, nickname, isStaff, additionalProperties);
    }
}
