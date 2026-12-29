package io.github.piotr_janczukowicz.bitbucket.cloud.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class BitbucketParticipantBuilder {

    private String type;
    private BitbucketAccount user;
    private BitbucketParticipantRole role;
    private Boolean approved;
    private BitbucketParticipantState state;
    private Instant participatedOn;
    private Map<String, Object> additionalProperties;

    private BitbucketParticipantBuilder() {}

    public static BitbucketParticipantBuilder builder() {
        return new BitbucketParticipantBuilder();
    }

    public static BitbucketParticipantBuilder builder(final BitbucketParticipant from) {
        return new BitbucketParticipantBuilder()
                .type(from.type())
                .user(from.user())
                .role(from.role())
                .approved(from.approved())
                .state(from.state())
                .participatedOn(from.participatedOn())
                .additionalProperties(from.additionalProperties());
    }

    public BitbucketParticipantBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public BitbucketParticipantBuilder user(final BitbucketAccount user) {
        this.user = user;
        return this;
    }

    public BitbucketParticipantBuilder role(final BitbucketParticipantRole role) {
        this.role = role;
        return this;
    }

    public BitbucketParticipantBuilder approved(final Boolean approved) {
        this.approved = approved;
        return this;
    }

    public BitbucketParticipantBuilder state(final BitbucketParticipantState state) {
        this.state = state;
        return this;
    }

    public BitbucketParticipantBuilder participatedOn(final Instant participatedOn) {
        this.participatedOn = participatedOn;
        return this;
    }

    public BitbucketParticipantBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public BitbucketParticipant build() {
        return new BitbucketParticipant(type, user, role, approved, state, participatedOn, additionalProperties);
    }
}
