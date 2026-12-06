package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitContributionsByRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionCalendarSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionCommitContributionsByRepositoryFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionIssueContributionsByRepositoryFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionIssueContributionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionPullRequestContributionsByRepositoryFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionPullRequestContributionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionPullRequestReviewContributionsByRepositoryFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionPullRequestReviewContributionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionRepositoryContributionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionTotalIssueContributionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionTotalPullRequestContributionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionTotalRepositoriesWithContributedIssuesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionTotalRepositoriesWithContributedPullRequestsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributionsCollectionTotalRepositoryContributionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreatedIssueContributionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreatedPullRequestContributionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreatedPullRequestReviewContributionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreatedRepositoryContributionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubJoinedGitHubContributionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubContributionsCollectionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"commitContributionsByRepository\":[{\"resourcePath\": \"x\"}]" + ","
            + "\"contributionCalendar\":{\"colors\": [\"x\"]}" + "," + "\"contributionYears\":[1]" + ","
            + "\"doesEndInCurrentMonth\":true" + "," + "\"earliestRestrictedContributionDate\":\"2024-05-01\"" + ","
            + "\"endedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"firstIssueContribution\":{\"__typename\": \"CreatedIssueContribution\", \"isRestricted\": true}" + ","
            + "\"firstPullRequestContribution\":{\"__typename\": \"CreatedPullRequestContribution\", \"isRestricted\": true}"
            + ","
            + "\"firstRepositoryContribution\":{\"__typename\": \"CreatedRepositoryContribution\", \"isRestricted\": true}"
            + "," + "\"hasActivityInThePast\":true" + "," + "\"hasAnyContributions\":true" + ","
            + "\"hasAnyRestrictedContributions\":true" + "," + "\"isSingleDay\":true" + ","
            + "\"issueContributions\":{\"nodes\": [{\"isRestricted\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"issueContributionsByRepository\":[{\"contributions\": {\"nodes\": [{\"isRestricted\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}}]"
            + "," + "\"joinedGitHubContribution\":{\"isRestricted\": true}" + ","
            + "\"latestRestrictedContributionDate\":\"2024-05-01\"" + ","
            + "\"mostRecentCollectionWithActivity\":{\"contributionYears\": [1]}" + ","
            + "\"mostRecentCollectionWithoutActivity\":{\"contributionYears\": [1]}" + ","
            + "\"popularIssueContribution\":{\"isRestricted\": true}" + ","
            + "\"popularPullRequestContribution\":{\"isRestricted\": true}" + ","
            + "\"pullRequestContributions\":{\"nodes\": [{\"isRestricted\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"pullRequestContributionsByRepository\":[{\"contributions\": {\"nodes\": [{\"isRestricted\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}}]"
            + ","
            + "\"pullRequestReviewContributions\":{\"nodes\": [{\"isRestricted\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"pullRequestReviewContributionsByRepository\":[{\"contributions\": {\"nodes\": [{\"isRestricted\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}}]"
            + ","
            + "\"repositoryContributions\":{\"nodes\": [{\"isRestricted\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"restrictedContributionsCount\":1" + "," + "\"startedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"totalCommitContributions\":1" + "," + "\"totalIssueContributions\":1" + ","
            + "\"totalPullRequestContributions\":1" + "," + "\"totalPullRequestReviewContributions\":1" + ","
            + "\"totalRepositoriesWithContributedCommits\":1" + "," + "\"totalRepositoriesWithContributedIssues\":1"
            + "," + "\"totalRepositoriesWithContributedPullRequestReviews\":1" + ","
            + "\"totalRepositoriesWithContributedPullRequests\":1" + "," + "\"totalRepositoryContributions\":1" + ","
            + "\"user\":{\"anyPinnableItems\": true}" + "}";

    private static List<Object> readWithArguments(final GitHubContributionsCollectionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.commitContributionsByRepository(
                GitHubContributionsCollectionCommitContributionsByRepositoryFilterBuilder.builder()
                        .maxRepositories(1)
                        .build(),
                GitHubCommitContributionsByRepositorySelector::resourcePath));
        values.add(selector.contributionCalendar(GitHubContributionCalendarSelector::colors));
        values.add(selector.contributionYears());
        values.add(selector.doesEndInCurrentMonth());
        values.add(selector.earliestRestrictedContributionDate());
        values.add(selector.endedAt());
        values.add(selector.firstIssueContribution(child -> child.on(
                GitHubCreatedIssueContributionSelector.class, GitHubCreatedIssueContributionSelector::isRestricted)));
        values.add(selector.firstPullRequestContribution(child -> child.on(
                GitHubCreatedPullRequestContributionSelector.class,
                GitHubCreatedPullRequestContributionSelector::isRestricted)));
        values.add(selector.firstRepositoryContribution(child -> child.on(
                GitHubCreatedRepositoryContributionSelector.class,
                GitHubCreatedRepositoryContributionSelector::isRestricted)));
        values.add(selector.hasActivityInThePast());
        values.add(selector.hasAnyContributions());
        values.add(selector.hasAnyRestrictedContributions());
        values.add(selector.isSingleDay());
        values.add(selector.issueContributions(
                Paging.first(1),
                GitHubContributionsCollectionIssueContributionsFilterBuilder.builder()
                        .excludeFirst(true)
                        .excludePopular(true)
                        .orderBy(GitHubContributionOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .build())
                        .build(),
                GitHubCreatedIssueContributionSelector::isRestricted));
        values.add(selector.issueContributionsByRepository(
                GitHubContributionsCollectionIssueContributionsByRepositoryFilterBuilder.builder()
                        .excludeFirst(true)
                        .excludePopular(true)
                        .maxRepositories(1)
                        .build(),
                child -> child.contributions(Paging.first(1), GitHubCreatedIssueContributionSelector::isRestricted)));
        values.add(selector.joinedGitHubContribution(GitHubJoinedGitHubContributionSelector::isRestricted));
        values.add(selector.latestRestrictedContributionDate());
        values.add(selector.mostRecentCollectionWithActivity(GitHubContributionsCollectionSelector::contributionYears));
        values.add(
                selector.mostRecentCollectionWithoutActivity(GitHubContributionsCollectionSelector::contributionYears));
        values.add(selector.popularIssueContribution(GitHubCreatedIssueContributionSelector::isRestricted));
        values.add(selector.popularPullRequestContribution(GitHubCreatedPullRequestContributionSelector::isRestricted));
        values.add(selector.pullRequestContributions(
                Paging.first(1),
                GitHubContributionsCollectionPullRequestContributionsFilterBuilder.builder()
                        .excludeFirst(true)
                        .excludePopular(true)
                        .orderBy(GitHubContributionOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .build())
                        .build(),
                GitHubCreatedPullRequestContributionSelector::isRestricted));
        values.add(selector.pullRequestContributionsByRepository(
                GitHubContributionsCollectionPullRequestContributionsByRepositoryFilterBuilder.builder()
                        .excludeFirst(true)
                        .excludePopular(true)
                        .maxRepositories(1)
                        .build(),
                child -> child.contributions(
                        Paging.first(1), GitHubCreatedPullRequestContributionSelector::isRestricted)));
        values.add(selector.pullRequestReviewContributions(
                Paging.first(1),
                GitHubContributionsCollectionPullRequestReviewContributionsFilterBuilder.builder()
                        .orderBy(GitHubContributionOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .build())
                        .build(),
                GitHubCreatedPullRequestReviewContributionSelector::isRestricted));
        values.add(selector.pullRequestReviewContributionsByRepository(
                GitHubContributionsCollectionPullRequestReviewContributionsByRepositoryFilterBuilder.builder()
                        .maxRepositories(1)
                        .build(),
                child -> child.contributions(
                        Paging.first(1), GitHubCreatedPullRequestReviewContributionSelector::isRestricted)));
        values.add(selector.repositoryContributions(
                Paging.first(1),
                GitHubContributionsCollectionRepositoryContributionsFilterBuilder.builder()
                        .excludeFirst(true)
                        .orderBy(GitHubContributionOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .build())
                        .build(),
                GitHubCreatedRepositoryContributionSelector::isRestricted));
        values.add(selector.restrictedContributionsCount());
        values.add(selector.startedAt());
        values.add(selector.totalCommitContributions());
        values.add(selector.totalIssueContributions(
                GitHubContributionsCollectionTotalIssueContributionsFilterBuilder.builder()
                        .excludeFirst(true)
                        .excludePopular(true)
                        .build()));
        values.add(selector.totalPullRequestContributions(
                GitHubContributionsCollectionTotalPullRequestContributionsFilterBuilder.builder()
                        .excludeFirst(true)
                        .excludePopular(true)
                        .build()));
        values.add(selector.totalPullRequestReviewContributions());
        values.add(selector.totalRepositoriesWithContributedCommits());
        values.add(selector.totalRepositoriesWithContributedIssues(
                GitHubContributionsCollectionTotalRepositoriesWithContributedIssuesFilterBuilder.builder()
                        .excludeFirst(true)
                        .excludePopular(true)
                        .build()));
        values.add(selector.totalRepositoriesWithContributedPullRequestReviews());
        values.add(selector.totalRepositoriesWithContributedPullRequests(
                GitHubContributionsCollectionTotalRepositoriesWithContributedPullRequestsFilterBuilder.builder()
                        .excludeFirst(true)
                        .excludePopular(true)
                        .build()));
        values.add(selector.totalRepositoryContributions(
                GitHubContributionsCollectionTotalRepositoryContributionsFilterBuilder.builder()
                        .excludeFirst(true)
                        .build()));
        values.add(selector.user(GitHubUserSelector::anyPinnableItems));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubContributionsCollectionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(
                selector.commitContributionsByRepository(GitHubCommitContributionsByRepositorySelector::resourcePath));
        values.add(selector.issueContributions(Paging.first(1), GitHubCreatedIssueContributionSelector::isRestricted));
        values.add(selector.issueContributionsByRepository(
                child -> child.contributions(Paging.first(1), GitHubCreatedIssueContributionSelector::isRestricted)));
        values.add(selector.pullRequestContributions(
                Paging.first(1), GitHubCreatedPullRequestContributionSelector::isRestricted));
        values.add(selector.pullRequestContributionsByRepository(child ->
                child.contributions(Paging.first(1), GitHubCreatedPullRequestContributionSelector::isRestricted)));
        values.add(selector.pullRequestReviewContributions(
                Paging.first(1), GitHubCreatedPullRequestReviewContributionSelector::isRestricted));
        values.add(selector.pullRequestReviewContributionsByRepository(child -> child.contributions(
                Paging.first(1), GitHubCreatedPullRequestReviewContributionSelector::isRestricted)));
        values.add(selector.repositoryContributions(
                Paging.first(1), GitHubCreatedRepositoryContributionSelector::isRestricted));
        values.add(selector.totalIssueContributions());
        values.add(selector.totalPullRequestContributions());
        values.add(selector.totalRepositoriesWithContributedIssues());
        values.add(selector.totalRepositoriesWithContributedPullRequests());
        values.add(selector.totalRepositoryContributions());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubContributionsCollectionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubContributionsCollectionSelectorImpl::new,
                GitHubContributionsCollectionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of("x"),
                        List.of("x"),
                        List.of(1),
                        true,
                        LocalDate.of(2024, 5, 1),
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true,
                        true,
                        true,
                        true,
                        true,
                        true,
                        true,
                        new Connection<>(List.of(true), false, null),
                        List.of(new Connection<>(List.of(true), false, null)),
                        true,
                        LocalDate.of(2024, 5, 1),
                        List.of(1),
                        List.of(1),
                        true,
                        true,
                        new Connection<>(List.of(true), false, null),
                        List.of(new Connection<>(List.of(true), false, null)),
                        new Connection<>(List.of(true), false, null),
                        List.of(new Connection<>(List.of(true), false, null)),
                        new Connection<>(List.of(true), false, null),
                        1,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        1,
                        1,
                        1,
                        1,
                        1,
                        1,
                        1,
                        1,
                        1,
                        true);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubContributionsCollectionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubContributionsCollectionSelectorImpl::new,
                GitHubContributionsCollectionSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of("x"),
                        new Connection<>(List.of(true), false, null),
                        List.of(new Connection<>(List.of(true), false, null)),
                        new Connection<>(List.of(true), false, null),
                        List.of(new Connection<>(List.of(true), false, null)),
                        new Connection<>(List.of(true), false, null),
                        List.of(new Connection<>(List.of(true), false, null)),
                        new Connection<>(List.of(true), false, null),
                        1,
                        1,
                        1,
                        1,
                        1);
    }
}
