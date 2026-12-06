package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubContributionsCollectionSelector {

    <R extends @Nullable Object> List<R> commitContributionsByRepository(
            GitHubContributionsCollectionCommitContributionsByRepositoryFilter filter,
            Function<GitHubCommitContributionsByRepositorySelector, R> selection);

    <R extends @Nullable Object> List<R> commitContributionsByRepository(
            Function<GitHubCommitContributionsByRepositorySelector, R> selection);

    <R extends @Nullable Object> R contributionCalendar(Function<GitHubContributionCalendarSelector, R> selection);

    List<Integer> contributionYears();

    boolean doesEndInCurrentMonth();

    @Nullable LocalDate earliestRestrictedContributionDate();

    Instant endedAt();

    <R extends @Nullable Object> @Nullable R firstIssueContribution(
            Function<GitHubCreatedIssueOrRestrictedContributionSelector, R> selection);

    <R extends @Nullable Object> @Nullable R firstPullRequestContribution(
            Function<GitHubCreatedPullRequestOrRestrictedContributionSelector, R> selection);

    <R extends @Nullable Object> @Nullable R firstRepositoryContribution(
            Function<GitHubCreatedRepositoryOrRestrictedContributionSelector, R> selection);

    boolean hasActivityInThePast();

    boolean hasAnyContributions();

    boolean hasAnyRestrictedContributions();

    boolean isSingleDay();

    <R extends @Nullable Object> Connection<R> issueContributions(
            Paging paging,
            GitHubContributionsCollectionIssueContributionsFilter filter,
            Function<GitHubCreatedIssueContributionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> issueContributions(
            Paging paging, Function<GitHubCreatedIssueContributionSelector, R> selection);

    <R extends @Nullable Object> List<R> issueContributionsByRepository(
            GitHubContributionsCollectionIssueContributionsByRepositoryFilter filter,
            Function<GitHubIssueContributionsByRepositorySelector, R> selection);

    <R extends @Nullable Object> List<R> issueContributionsByRepository(
            Function<GitHubIssueContributionsByRepositorySelector, R> selection);

    <R extends @Nullable Object> @Nullable R joinedGitHubContribution(
            Function<GitHubJoinedGitHubContributionSelector, R> selection);

    @Nullable LocalDate latestRestrictedContributionDate();

    <R extends @Nullable Object> @Nullable R mostRecentCollectionWithActivity(
            Function<GitHubContributionsCollectionSelector, R> selection);

    <R extends @Nullable Object> @Nullable R mostRecentCollectionWithoutActivity(
            Function<GitHubContributionsCollectionSelector, R> selection);

    <R extends @Nullable Object> @Nullable R popularIssueContribution(
            Function<GitHubCreatedIssueContributionSelector, R> selection);

    <R extends @Nullable Object> @Nullable R popularPullRequestContribution(
            Function<GitHubCreatedPullRequestContributionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pullRequestContributions(
            Paging paging,
            GitHubContributionsCollectionPullRequestContributionsFilter filter,
            Function<GitHubCreatedPullRequestContributionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pullRequestContributions(
            Paging paging, Function<GitHubCreatedPullRequestContributionSelector, R> selection);

    <R extends @Nullable Object> List<R> pullRequestContributionsByRepository(
            GitHubContributionsCollectionPullRequestContributionsByRepositoryFilter filter,
            Function<GitHubPullRequestContributionsByRepositorySelector, R> selection);

    <R extends @Nullable Object> List<R> pullRequestContributionsByRepository(
            Function<GitHubPullRequestContributionsByRepositorySelector, R> selection);

    <R extends @Nullable Object> Connection<R> pullRequestReviewContributions(
            Paging paging,
            GitHubContributionsCollectionPullRequestReviewContributionsFilter filter,
            Function<GitHubCreatedPullRequestReviewContributionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pullRequestReviewContributions(
            Paging paging, Function<GitHubCreatedPullRequestReviewContributionSelector, R> selection);

    <R extends @Nullable Object> List<R> pullRequestReviewContributionsByRepository(
            GitHubContributionsCollectionPullRequestReviewContributionsByRepositoryFilter filter,
            Function<GitHubPullRequestReviewContributionsByRepositorySelector, R> selection);

    <R extends @Nullable Object> List<R> pullRequestReviewContributionsByRepository(
            Function<GitHubPullRequestReviewContributionsByRepositorySelector, R> selection);

    <R extends @Nullable Object> Connection<R> repositoryContributions(
            Paging paging,
            GitHubContributionsCollectionRepositoryContributionsFilter filter,
            Function<GitHubCreatedRepositoryContributionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> repositoryContributions(
            Paging paging, Function<GitHubCreatedRepositoryContributionSelector, R> selection);

    int restrictedContributionsCount();

    Instant startedAt();

    int totalCommitContributions();

    int totalIssueContributions(GitHubContributionsCollectionTotalIssueContributionsFilter filter);

    int totalIssueContributions();

    int totalPullRequestContributions(GitHubContributionsCollectionTotalPullRequestContributionsFilter filter);

    int totalPullRequestContributions();

    int totalPullRequestReviewContributions();

    int totalRepositoriesWithContributedCommits();

    int totalRepositoriesWithContributedIssues(
            GitHubContributionsCollectionTotalRepositoriesWithContributedIssuesFilter filter);

    int totalRepositoriesWithContributedIssues();

    int totalRepositoriesWithContributedPullRequestReviews();

    int totalRepositoriesWithContributedPullRequests(
            GitHubContributionsCollectionTotalRepositoriesWithContributedPullRequestsFilter filter);

    int totalRepositoriesWithContributedPullRequests();

    int totalRepositoryContributions(GitHubContributionsCollectionTotalRepositoryContributionsFilter filter);

    int totalRepositoryContributions();

    <R extends @Nullable Object> R user(Function<GitHubUserSelector, R> selection);
}
