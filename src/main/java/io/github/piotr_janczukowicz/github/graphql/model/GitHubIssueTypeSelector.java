package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubIssueTypeSelector {

    GitHubIssueTypeColor color();

    @Nullable String description();

    String id();

    boolean isEnabled();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    boolean isPrivate();

    <R extends @Nullable Object> Connection<R> issues(
            String repositoryId,
            Paging paging,
            GitHubIssueTypeIssuesFilter filter,
            Function<GitHubIssueSelector, R> selection);

    <R extends @Nullable Object> Connection<R> issues(
            String repositoryId, Paging paging, Function<GitHubIssueSelector, R> selection);

    String name();

    <R extends @Nullable Object> List<R> pinnedFields(Function<GitHubIssueFieldsSelector, R> selection);
}
