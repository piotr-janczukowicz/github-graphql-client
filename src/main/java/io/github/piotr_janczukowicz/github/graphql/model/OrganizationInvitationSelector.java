package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface OrganizationInvitationSelector {

    Instant createdAt();

    @Nullable String email();

    String id();

    OrganizationInvitationSource invitationSource();

    OrganizationInvitationType invitationType();

    <R> @Nullable R invitee(Function<UserSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R> R inviter(Function<UserSelector, R> selection);

    <R> @Nullable R inviterActor(Function<UserSelector, R> selection);

    <R> R organization(Function<OrganizationSelector, R> selection);

    OrganizationInvitationRole role();
}
