package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubOrganizationInvitationSelector {

    Instant createdAt();

    @Nullable String email();

    String id();

    GitHubOrganizationInvitationSource invitationSource();

    GitHubOrganizationInvitationType invitationType();

    <R extends @Nullable Object> @Nullable R invitee(Function<GitHubUserSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> R inviter(Function<GitHubUserSelector, R> selection);

    <R extends @Nullable Object> @Nullable R inviterActor(Function<GitHubUserSelector, R> selection);

    <R extends @Nullable Object> R organization(Function<GitHubOrganizationSelector, R> selection);

    GitHubOrganizationInvitationRole role();
}
