package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitContributionsByRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionCalendarSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionCommitContributionsByRepositoryFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionCommitContributionsByRepositoryFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionIssueContributionsByRepositoryFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionIssueContributionsByRepositoryFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionIssueContributionsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionIssueContributionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionPullRequestContributionsByRepositoryFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionPullRequestContributionsByRepositoryFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionPullRequestContributionsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionPullRequestContributionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionPullRequestReviewContributionsByRepositoryFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionPullRequestReviewContributionsByRepositoryFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionPullRequestReviewContributionsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionPullRequestReviewContributionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionRepositoryContributionsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionRepositoryContributionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionTotalIssueContributionsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionTotalIssueContributionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionTotalPullRequestContributionsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionTotalPullRequestContributionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionTotalRepositoriesWithContributedIssuesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionTotalRepositoriesWithContributedIssuesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionTotalRepositoriesWithContributedPullRequestsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionTotalRepositoriesWithContributedPullRequestsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionTotalRepositoryContributionsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionTotalRepositoryContributionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreatedIssueContributionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreatedIssueOrRestrictedContributionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreatedPullRequestContributionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreatedPullRequestOrRestrictedContributionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreatedPullRequestReviewContributionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreatedRepositoryContributionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreatedRepositoryOrRestrictedContributionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueContributionsByRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubJoinedGitHubContributionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestContributionsByRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewContributionsByRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubContributionsCollectionSelectorImpl implements GitHubContributionsCollectionSelector {

    private static final String TYPE_INT = "Int";
    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String TYPE_BOOLEAN = "Boolean";
    private static final String TYPE_CONTRIBUTION_ORDER = "ContributionOrder";
    private static final String PARAM_FILTER = "filter";
    private static final String MAX_REPOSITORIES = "maxRepositories";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";
    private static final String EXCLUDE_FIRST = "excludeFirst";
    private static final String EXCLUDE_POPULAR = "excludePopular";
    private static final String ORDER_BY = "orderBy";

    private final Cursor cursor;

    GitHubContributionsCollectionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> commitContributionsByRepository(
            final GitHubContributionsCollectionCommitContributionsByRepositoryFilter filter,
            final Function<GitHubCommitContributionsByRepositorySelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredList(
                "commitContributionsByRepository",
                child -> selection.apply(new GitHubCommitContributionsByRepositorySelectorImpl(child)),
                Argument.of(MAX_REPOSITORIES, TYPE_INT, filter.maxRepositories()));
    }

    @Override
    public <R extends @Nullable Object> List<R> commitContributionsByRepository(
            final Function<GitHubCommitContributionsByRepositorySelector, R> selection) {
        return commitContributionsByRepository(
                GitHubContributionsCollectionCommitContributionsByRepositoryFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> R contributionCalendar(
            final Function<GitHubContributionCalendarSelector, R> selection) {
        return cursor.requiredObject(
                "contributionCalendar", child -> selection.apply(new GitHubContributionCalendarSelectorImpl(child)));
    }

    @Override
    public List<Integer> contributionYears() {
        return cursor.requiredScalarList("contributionYears", LeafType.INT);
    }

    @Override
    public boolean doesEndInCurrentMonth() {
        return cursor.requiredScalar("doesEndInCurrentMonth", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable LocalDate earliestRestrictedContributionDate() {
        return cursor.scalar("earliestRestrictedContributionDate", LeafType.LOCAL_DATE);
    }

    @Override
    public Instant endedAt() {
        return cursor.requiredScalar("endedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R firstIssueContribution(
            final Function<GitHubCreatedIssueOrRestrictedContributionSelector, R> selection) {
        return cursor.object(
                "firstIssueContribution",
                child -> selection.apply(new GitHubCreatedIssueOrRestrictedContributionSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R firstPullRequestContribution(
            final Function<GitHubCreatedPullRequestOrRestrictedContributionSelector, R> selection) {
        return cursor.object(
                "firstPullRequestContribution",
                child -> selection.apply(new GitHubCreatedPullRequestOrRestrictedContributionSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R firstRepositoryContribution(
            final Function<GitHubCreatedRepositoryOrRestrictedContributionSelector, R> selection) {
        return cursor.object(
                "firstRepositoryContribution",
                child -> selection.apply(new GitHubCreatedRepositoryOrRestrictedContributionSelectorImpl(child)));
    }

    @Override
    public boolean hasActivityInThePast() {
        return cursor.requiredScalar("hasActivityInThePast", LeafType.BOOLEAN);
    }

    @Override
    public boolean hasAnyContributions() {
        return cursor.requiredScalar("hasAnyContributions", LeafType.BOOLEAN);
    }

    @Override
    public boolean hasAnyRestrictedContributions() {
        return cursor.requiredScalar("hasAnyRestrictedContributions", LeafType.BOOLEAN);
    }

    @Override
    public boolean isSingleDay() {
        return cursor.requiredScalar("isSingleDay", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> issueContributions(
            final Paging paging,
            final GitHubContributionsCollectionIssueContributionsFilter filter,
            final Function<GitHubCreatedIssueContributionSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "issueContributions",
                child -> selection.apply(new GitHubCreatedIssueContributionSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(EXCLUDE_FIRST, TYPE_BOOLEAN, filter.excludeFirst()),
                Argument.of(EXCLUDE_POPULAR, TYPE_BOOLEAN, filter.excludePopular()),
                Argument.of(ORDER_BY, TYPE_CONTRIBUTION_ORDER, filter.orderBy(), GitHubContributionOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> issueContributions(
            final Paging paging, final Function<GitHubCreatedIssueContributionSelector, R> selection) {
        return issueContributions(
                paging,
                GitHubContributionsCollectionIssueContributionsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> List<R> issueContributionsByRepository(
            final GitHubContributionsCollectionIssueContributionsByRepositoryFilter filter,
            final Function<GitHubIssueContributionsByRepositorySelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredList(
                "issueContributionsByRepository",
                child -> selection.apply(new GitHubIssueContributionsByRepositorySelectorImpl(child)),
                Argument.of(EXCLUDE_FIRST, TYPE_BOOLEAN, filter.excludeFirst()),
                Argument.of(EXCLUDE_POPULAR, TYPE_BOOLEAN, filter.excludePopular()),
                Argument.of(MAX_REPOSITORIES, TYPE_INT, filter.maxRepositories()));
    }

    @Override
    public <R extends @Nullable Object> List<R> issueContributionsByRepository(
            final Function<GitHubIssueContributionsByRepositorySelector, R> selection) {
        return issueContributionsByRepository(
                GitHubContributionsCollectionIssueContributionsByRepositoryFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R joinedGitHubContribution(
            final Function<GitHubJoinedGitHubContributionSelector, R> selection) {
        return cursor.object(
                "joinedGitHubContribution",
                child -> selection.apply(new GitHubJoinedGitHubContributionSelectorImpl(child)));
    }

    @Override
    public @Nullable LocalDate latestRestrictedContributionDate() {
        return cursor.scalar("latestRestrictedContributionDate", LeafType.LOCAL_DATE);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R mostRecentCollectionWithActivity(
            final Function<GitHubContributionsCollectionSelector, R> selection) {
        return cursor.object(
                "mostRecentCollectionWithActivity",
                child -> selection.apply(new GitHubContributionsCollectionSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R mostRecentCollectionWithoutActivity(
            final Function<GitHubContributionsCollectionSelector, R> selection) {
        return cursor.object(
                "mostRecentCollectionWithoutActivity",
                child -> selection.apply(new GitHubContributionsCollectionSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R popularIssueContribution(
            final Function<GitHubCreatedIssueContributionSelector, R> selection) {
        return cursor.object(
                "popularIssueContribution",
                child -> selection.apply(new GitHubCreatedIssueContributionSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R popularPullRequestContribution(
            final Function<GitHubCreatedPullRequestContributionSelector, R> selection) {
        return cursor.object(
                "popularPullRequestContribution",
                child -> selection.apply(new GitHubCreatedPullRequestContributionSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pullRequestContributions(
            final Paging paging,
            final GitHubContributionsCollectionPullRequestContributionsFilter filter,
            final Function<GitHubCreatedPullRequestContributionSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "pullRequestContributions",
                child -> selection.apply(new GitHubCreatedPullRequestContributionSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(EXCLUDE_FIRST, TYPE_BOOLEAN, filter.excludeFirst()),
                Argument.of(EXCLUDE_POPULAR, TYPE_BOOLEAN, filter.excludePopular()),
                Argument.of(ORDER_BY, TYPE_CONTRIBUTION_ORDER, filter.orderBy(), GitHubContributionOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pullRequestContributions(
            final Paging paging, final Function<GitHubCreatedPullRequestContributionSelector, R> selection) {
        return pullRequestContributions(
                paging,
                GitHubContributionsCollectionPullRequestContributionsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> List<R> pullRequestContributionsByRepository(
            final GitHubContributionsCollectionPullRequestContributionsByRepositoryFilter filter,
            final Function<GitHubPullRequestContributionsByRepositorySelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredList(
                "pullRequestContributionsByRepository",
                child -> selection.apply(new GitHubPullRequestContributionsByRepositorySelectorImpl(child)),
                Argument.of(EXCLUDE_FIRST, TYPE_BOOLEAN, filter.excludeFirst()),
                Argument.of(EXCLUDE_POPULAR, TYPE_BOOLEAN, filter.excludePopular()),
                Argument.of(MAX_REPOSITORIES, TYPE_INT, filter.maxRepositories()));
    }

    @Override
    public <R extends @Nullable Object> List<R> pullRequestContributionsByRepository(
            final Function<GitHubPullRequestContributionsByRepositorySelector, R> selection) {
        return pullRequestContributionsByRepository(
                GitHubContributionsCollectionPullRequestContributionsByRepositoryFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pullRequestReviewContributions(
            final Paging paging,
            final GitHubContributionsCollectionPullRequestReviewContributionsFilter filter,
            final Function<GitHubCreatedPullRequestReviewContributionSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "pullRequestReviewContributions",
                child -> selection.apply(new GitHubCreatedPullRequestReviewContributionSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(ORDER_BY, TYPE_CONTRIBUTION_ORDER, filter.orderBy(), GitHubContributionOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pullRequestReviewContributions(
            final Paging paging, final Function<GitHubCreatedPullRequestReviewContributionSelector, R> selection) {
        return pullRequestReviewContributions(
                paging,
                GitHubContributionsCollectionPullRequestReviewContributionsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> List<R> pullRequestReviewContributionsByRepository(
            final GitHubContributionsCollectionPullRequestReviewContributionsByRepositoryFilter filter,
            final Function<GitHubPullRequestReviewContributionsByRepositorySelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredList(
                "pullRequestReviewContributionsByRepository",
                child -> selection.apply(new GitHubPullRequestReviewContributionsByRepositorySelectorImpl(child)),
                Argument.of(MAX_REPOSITORIES, TYPE_INT, filter.maxRepositories()));
    }

    @Override
    public <R extends @Nullable Object> List<R> pullRequestReviewContributionsByRepository(
            final Function<GitHubPullRequestReviewContributionsByRepositorySelector, R> selection) {
        return pullRequestReviewContributionsByRepository(
                GitHubContributionsCollectionPullRequestReviewContributionsByRepositoryFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> repositoryContributions(
            final Paging paging,
            final GitHubContributionsCollectionRepositoryContributionsFilter filter,
            final Function<GitHubCreatedRepositoryContributionSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "repositoryContributions",
                child -> selection.apply(new GitHubCreatedRepositoryContributionSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(EXCLUDE_FIRST, TYPE_BOOLEAN, filter.excludeFirst()),
                Argument.of(ORDER_BY, TYPE_CONTRIBUTION_ORDER, filter.orderBy(), GitHubContributionOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> repositoryContributions(
            final Paging paging, final Function<GitHubCreatedRepositoryContributionSelector, R> selection) {
        return repositoryContributions(
                paging,
                GitHubContributionsCollectionRepositoryContributionsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public int restrictedContributionsCount() {
        return cursor.requiredScalar("restrictedContributionsCount", LeafType.INT);
    }

    @Override
    public Instant startedAt() {
        return cursor.requiredScalar("startedAt", LeafType.INSTANT);
    }

    @Override
    public int totalCommitContributions() {
        return cursor.requiredScalar("totalCommitContributions", LeafType.INT);
    }

    @Override
    public int totalIssueContributions(final GitHubContributionsCollectionTotalIssueContributionsFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredScalar(
                "totalIssueContributions",
                LeafType.INT,
                Argument.of(EXCLUDE_FIRST, TYPE_BOOLEAN, filter.excludeFirst()),
                Argument.of(EXCLUDE_POPULAR, TYPE_BOOLEAN, filter.excludePopular()));
    }

    @Override
    public int totalIssueContributions() {
        return totalIssueContributions(GitHubContributionsCollectionTotalIssueContributionsFilterBuilder.builder()
                .build());
    }

    @Override
    public int totalPullRequestContributions(
            final GitHubContributionsCollectionTotalPullRequestContributionsFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredScalar(
                "totalPullRequestContributions",
                LeafType.INT,
                Argument.of(EXCLUDE_FIRST, TYPE_BOOLEAN, filter.excludeFirst()),
                Argument.of(EXCLUDE_POPULAR, TYPE_BOOLEAN, filter.excludePopular()));
    }

    @Override
    public int totalPullRequestContributions() {
        return totalPullRequestContributions(
                GitHubContributionsCollectionTotalPullRequestContributionsFilterBuilder.builder()
                        .build());
    }

    @Override
    public int totalPullRequestReviewContributions() {
        return cursor.requiredScalar("totalPullRequestReviewContributions", LeafType.INT);
    }

    @Override
    public int totalRepositoriesWithContributedCommits() {
        return cursor.requiredScalar("totalRepositoriesWithContributedCommits", LeafType.INT);
    }

    @Override
    public int totalRepositoriesWithContributedIssues(
            final GitHubContributionsCollectionTotalRepositoriesWithContributedIssuesFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredScalar(
                "totalRepositoriesWithContributedIssues",
                LeafType.INT,
                Argument.of(EXCLUDE_FIRST, TYPE_BOOLEAN, filter.excludeFirst()),
                Argument.of(EXCLUDE_POPULAR, TYPE_BOOLEAN, filter.excludePopular()));
    }

    @Override
    public int totalRepositoriesWithContributedIssues() {
        return totalRepositoriesWithContributedIssues(
                GitHubContributionsCollectionTotalRepositoriesWithContributedIssuesFilterBuilder.builder()
                        .build());
    }

    @Override
    public int totalRepositoriesWithContributedPullRequestReviews() {
        return cursor.requiredScalar("totalRepositoriesWithContributedPullRequestReviews", LeafType.INT);
    }

    @Override
    public int totalRepositoriesWithContributedPullRequests(
            final GitHubContributionsCollectionTotalRepositoriesWithContributedPullRequestsFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredScalar(
                "totalRepositoriesWithContributedPullRequests",
                LeafType.INT,
                Argument.of(EXCLUDE_FIRST, TYPE_BOOLEAN, filter.excludeFirst()),
                Argument.of(EXCLUDE_POPULAR, TYPE_BOOLEAN, filter.excludePopular()));
    }

    @Override
    public int totalRepositoriesWithContributedPullRequests() {
        return totalRepositoriesWithContributedPullRequests(
                GitHubContributionsCollectionTotalRepositoriesWithContributedPullRequestsFilterBuilder.builder()
                        .build());
    }

    @Override
    public int totalRepositoryContributions(
            final GitHubContributionsCollectionTotalRepositoryContributionsFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredScalar(
                "totalRepositoryContributions",
                LeafType.INT,
                Argument.of(EXCLUDE_FIRST, TYPE_BOOLEAN, filter.excludeFirst()));
    }

    @Override
    public int totalRepositoryContributions() {
        return totalRepositoryContributions(
                GitHubContributionsCollectionTotalRepositoryContributionsFilterBuilder.builder()
                        .build());
    }

    @Override
    public <R extends @Nullable Object> R user(final Function<GitHubUserSelector, R> selection) {
        return cursor.requiredObject("user", child -> selection.apply(new GitHubUserSelectorImpl(child)));
    }
}
