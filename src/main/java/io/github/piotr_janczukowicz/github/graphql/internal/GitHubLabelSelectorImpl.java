package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFilters;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelIssuesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelIssuesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelPullRequestsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelPullRequestsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubLabelSelectorImpl implements GitHubLabelSelector {

    private static final String TYPE_STRING = "String";

    private final Cursor cursor;

    GitHubLabelSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String color() {
        return cursor.requiredScalar("color", LeafType.STRING);
    }

    @Override
    public @Nullable Instant createdAt() {
        return cursor.scalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public boolean isDefault() {
        return cursor.requiredScalar("isDefault", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> issues(
            final Paging paging,
            final GitHubLabelIssuesFilter filter,
            final Function<GitHubIssueSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.requiredPage(
                "issues",
                child -> selection.apply(new GitHubIssueSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", TYPE_STRING, paging.cursor()),
                Argument.of("filterBy", "IssueFilters", filter.filterBy(), GitHubIssueFilters::toVariable),
                Argument.of("labels", "[String!]", filter.labels()),
                Argument.of("orderBy", "IssueOrder", filter.orderBy(), GitHubIssueOrder::toVariable),
                Argument.of("states", "[IssueState!]", filter.states(), GitHubIssueState::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> issues(
            final Paging paging, final Function<GitHubIssueSelector, R> selection) {
        return issues(paging, GitHubLabelIssuesFilterBuilder.builder().build(), selection);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pullRequests(
            final Paging paging,
            final GitHubLabelPullRequestsFilter filter,
            final Function<GitHubPullRequestSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.requiredPage(
                "pullRequests",
                child -> selection.apply(new GitHubPullRequestSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", TYPE_STRING, paging.cursor()),
                Argument.of("baseRefName", TYPE_STRING, filter.baseRefName()),
                Argument.of("headRefName", TYPE_STRING, filter.headRefName()),
                Argument.of("labels", "[String!]", filter.labels()),
                Argument.of("orderBy", "IssueOrder", filter.orderBy(), GitHubIssueOrder::toVariable),
                Argument.of("states", "[PullRequestState!]", filter.states(), GitHubPullRequestState::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pullRequests(
            final Paging paging, final Function<GitHubPullRequestSelector, R> selection) {
        return pullRequests(
                paging, GitHubLabelPullRequestsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> R repository(final Function<GitHubRepositorySelector, R> selection) {
        return cursor.requiredObject("repository", child -> selection.apply(new GitHubRepositorySelectorImpl(child)));
    }

    @Override
    public String resourcePath() {
        return cursor.requiredScalar("resourcePath", LeafType.STRING);
    }

    @Override
    public @Nullable Instant updatedAt() {
        return cursor.scalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }
}
