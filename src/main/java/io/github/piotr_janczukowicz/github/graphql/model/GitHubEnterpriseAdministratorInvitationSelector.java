package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubEnterpriseAdministratorInvitationSelector {

    Instant createdAt();

    @Nullable String email();

    <R extends @Nullable Object> R enterprise(Function<GitHubEnterpriseSelector, R> selection);

    String id();

    <R extends @Nullable Object> @Nullable R invitee(Function<GitHubUserSelector, R> selection);

    <R extends @Nullable Object> @Nullable R inviter(Function<GitHubUserSelector, R> selection);

    GitHubEnterpriseAdministratorRole role();
}
