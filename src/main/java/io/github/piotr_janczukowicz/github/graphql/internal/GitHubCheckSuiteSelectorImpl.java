package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubAppSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckConclusionState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckRunFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckRunSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckStatusState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckSuiteCheckRunsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckSuiteCheckRunsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckSuiteMatchingPullRequestsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckSuiteMatchingPullRequestsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckSuiteSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPushSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRefSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubWorkflowRunSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubCheckSuiteSelectorImpl implements GitHubCheckSuiteSelector {

    private static final String TYPE_STRING = "String";

    private final Cursor cursor;

    GitHubCheckSuiteSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R app(final Function<GitHubAppSelector, R> selection) {
        return cursor.object("app", child -> selection.apply(new GitHubAppSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R branch(final Function<GitHubRefSelector, R> selection) {
        return cursor.object("branch", child -> selection.apply(new GitHubRefSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> checkRuns(
            final Paging paging,
            final GitHubCheckSuiteCheckRunsFilter filter,
            final Function<GitHubCheckRunSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "checkRuns",
                child -> selection.apply(new GitHubCheckRunSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", TYPE_STRING, paging.cursor()),
                Argument.of("filterBy", "CheckRunFilter", filter.filterBy(), GitHubCheckRunFilter::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> checkRuns(
            final Paging paging, final Function<GitHubCheckRunSelector, R> selection) {
        return checkRuns(
                paging, GitHubCheckSuiteCheckRunsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> R commit(final Function<GitHubCommitSelector, R> selection) {
        return cursor.requiredObject("commit", child -> selection.apply(new GitHubCommitSelectorImpl(child)));
    }

    @Override
    public @Nullable GitHubCheckConclusionState conclusion() {
        return cursor.scalar(
                "conclusion",
                LeafType.ofEnum(GitHubCheckConclusionState::of, GitHubCheckConclusionState.ACTION_REQUIRED));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R creator(final Function<GitHubUserSelector, R> selection) {
        return cursor.object("creator", child -> selection.apply(new GitHubUserSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer databaseId() {
        return cursor.scalar("databaseId", LeafType.INT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> matchingPullRequests(
            final Paging paging,
            final GitHubCheckSuiteMatchingPullRequestsFilter filter,
            final Function<GitHubPullRequestSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "matchingPullRequests",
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
    public <R extends @Nullable Object> Connection<R> matchingPullRequests(
            final Paging paging, final Function<GitHubPullRequestSelector, R> selection) {
        return matchingPullRequests(
                paging,
                GitHubCheckSuiteMatchingPullRequestsFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R push(final Function<GitHubPushSelector, R> selection) {
        return cursor.object("push", child -> selection.apply(new GitHubPushSelectorImpl(child)));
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
    public GitHubCheckStatusState status() {
        return cursor.requiredScalar(
                "status", LeafType.ofEnum(GitHubCheckStatusState::of, GitHubCheckStatusState.COMPLETED));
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
    public <R extends @Nullable Object> @Nullable R workflowRun(
            final Function<GitHubWorkflowRunSelector, R> selection) {
        return cursor.object("workflowRun", child -> selection.apply(new GitHubWorkflowRunSelectorImpl(child)));
    }
}
