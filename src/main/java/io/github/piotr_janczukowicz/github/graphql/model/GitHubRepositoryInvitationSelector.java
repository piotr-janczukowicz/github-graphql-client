package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubRepositoryInvitationSelector {

    @Nullable String email();

    String id();

    <R extends @Nullable Object> @Nullable R invitee(Function<GitHubUserSelector, R> selection);

    <R extends @Nullable Object> R inviter(Function<GitHubUserSelector, R> selection);

    String permalink();

    GitHubRepositoryPermission permission();

    <R extends @Nullable Object> @Nullable R repository(Function<GitHubRepositoryInfoSelector, R> selection);
}
