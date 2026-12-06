package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubAssignableSelector {

    <R extends @Nullable Object> Connection<R> assignedActors(
            Paging paging, Function<GitHubAssigneeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> assignees(Paging paging, Function<GitHubUserSelector, R> selection);

    <R extends @Nullable Object> Connection<R> suggestedActors(
            Paging paging, GitHubAssignableSuggestedActorsFilter filter, Function<GitHubAssigneeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> suggestedActors(
            Paging paging, Function<GitHubAssigneeSelector, R> selection);

    boolean viewerCanAssign();

    <S, R extends @Nullable Object> @Nullable R on(Class<S> type, Function<S, R> selection);
}
