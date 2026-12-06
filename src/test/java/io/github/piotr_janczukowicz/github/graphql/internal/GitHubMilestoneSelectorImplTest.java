package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFiltersBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMilestoneIssuesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMilestonePullRequestsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMilestoneState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubMilestoneSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"closed\":true" + "," + "\"closedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"closedIssueCount\":1" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"creator\":{\"avatarUrl\": \"x\"}" + "," + "\"description\":\"x\"" + "," + "\"descriptionHTML\":\"x\""
            + "," + "\"dueOn\":\"2024-05-01T10:15:30Z\"" + "," + "\"id\":\"x\"" + ","
            + "\"issues\":{\"nodes\": [{\"activeLockReason\": \"OFF_TOPIC\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"number\":1" + "," + "\"openIssueCount\":1" + "," + "\"progressPercentage\":1.5" + ","
            + "\"pullRequests\":{\"nodes\": [{\"activeLockReason\": \"OFF_TOPIC\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"repository\":{\"allowUpdateBranch\": true}" + "," + "\"resourcePath\":\"x\"" + ","
            + "\"state\":\"CLOSED\"" + "," + "\"title\":\"x\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"url\":\"x\"" + "," + "\"viewerCanClose\":true" + "," + "\"viewerCanReopen\":true" + "}";

    private static List<Object> readWithArguments(final GitHubMilestoneSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.closed());
        values.add(selector.closedAt());
        values.add(selector.closedIssueCount());
        values.add(selector.createdAt());
        values.add(selector.creator(GitHubActorSelector::avatarUrl));
        values.add(selector.description());
        values.add(selector.descriptionHTML());
        values.add(selector.dueOn());
        values.add(selector.id());
        values.add(selector.issues(
                Paging.first(1),
                GitHubMilestoneIssuesFilterBuilder.builder()
                        .filterBy(GitHubIssueFiltersBuilder.builder().build())
                        .labels(List.of("x"))
                        .orderBy(GitHubIssueOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubIssueOrderField.COMMENTS)
                                .build())
                        .states(List.of(GitHubIssueState.CLOSED))
                        .build(),
                GitHubIssueSelector::activeLockReason));
        values.add(selector.number());
        values.add(selector.openIssueCount());
        values.add(selector.progressPercentage());
        values.add(selector.pullRequests(
                Paging.first(1),
                GitHubMilestonePullRequestsFilterBuilder.builder()
                        .baseRefName("x")
                        .headRefName("x")
                        .labels(List.of("x"))
                        .orderBy(GitHubIssueOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubIssueOrderField.COMMENTS)
                                .build())
                        .states(List.of(GitHubPullRequestState.CLOSED))
                        .build(),
                GitHubPullRequestSelector::activeLockReason));
        values.add(selector.repository(GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.resourcePath());
        values.add(selector.state());
        values.add(selector.title());
        values.add(selector.updatedAt());
        values.add(selector.url());
        values.add(selector.viewerCanClose());
        values.add(selector.viewerCanReopen());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubMilestoneSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.issues(Paging.first(1), GitHubIssueSelector::activeLockReason));
        values.add(selector.pullRequests(Paging.first(1), GitHubPullRequestSelector::activeLockReason));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubMilestoneSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubMilestoneSelectorImpl::new, GitHubMilestoneSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null),
                        1,
                        1,
                        1.5,
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null),
                        true,
                        "x",
                        GitHubMilestoneState.CLOSED,
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        true,
                        true);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubMilestoneSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubMilestoneSelectorImpl::new, GitHubMilestoneSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null),
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null));
    }
}
