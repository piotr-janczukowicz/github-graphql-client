package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFilters;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMilestoneIssuesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMilestoneIssuesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMilestonePullRequestsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMilestonePullRequestsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMilestoneSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMilestoneState;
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

final class GitHubMilestoneSelectorImpl implements GitHubMilestoneSelector {

    private static final String TYPE_STRING = "String";

    private final Cursor cursor;

    GitHubMilestoneSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean closed() {
        return cursor.requiredScalar("closed", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Instant closedAt() {
        return cursor.scalar("closedAt", LeafType.INSTANT);
    }

    @Override
    public int closedIssueCount() {
        return cursor.requiredScalar("closedIssueCount", LeafType.INT);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R creator(final Function<GitHubActorSelector, R> selection) {
        return cursor.object("creator", child -> selection.apply(new GitHubActorSelectorImpl(child)));
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String descriptionHTML() {
        return cursor.scalar("descriptionHTML", LeafType.STRING);
    }

    @Override
    public @Nullable Instant dueOn() {
        return cursor.scalar("dueOn", LeafType.INSTANT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> issues(
            final Paging paging,
            final GitHubMilestoneIssuesFilter filter,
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
        return issues(paging, GitHubMilestoneIssuesFilterBuilder.builder().build(), selection);
    }

    @Override
    public int number() {
        return cursor.requiredScalar("number", LeafType.INT);
    }

    @Override
    public int openIssueCount() {
        return cursor.requiredScalar("openIssueCount", LeafType.INT);
    }

    @Override
    public double progressPercentage() {
        return cursor.requiredScalar("progressPercentage", LeafType.FLOAT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pullRequests(
            final Paging paging,
            final GitHubMilestonePullRequestsFilter filter,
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
                paging, GitHubMilestonePullRequestsFilterBuilder.builder().build(), selection);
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
    public GitHubMilestoneState state() {
        return cursor.requiredScalar("state", LeafType.ofEnum(GitHubMilestoneState::of, GitHubMilestoneState.CLOSED));
    }

    @Override
    public String title() {
        return cursor.requiredScalar("title", LeafType.STRING);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }

    @Override
    public boolean viewerCanClose() {
        return cursor.requiredScalar("viewerCanClose", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanReopen() {
        return cursor.requiredScalar("viewerCanReopen", LeafType.BOOLEAN);
    }
}
