package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubAppSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckConclusionState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckRunFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckRunSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckStatusState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckSuiteCheckRunsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckSuiteMatchingPullRequestsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPushSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRefSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubWorkflowRunSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCheckSuiteSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE =
            "{" + "\"app\":{\"clientId\": \"x\"}" + "," + "\"branch\":{\"id\": \"x\"}" + ","
                    + "\"checkRuns\":{\"nodes\": [{\"completedAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "," + "\"commit\":{\"abbreviatedOid\": \"x\"}" + "," + "\"conclusion\":\"ACTION_REQUIRED\"" + ","
                    + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"creator\":{\"anyPinnableItems\": true}" + ","
                    + "\"databaseId\":1" + "," + "\"id\":\"x\"" + ","
                    + "\"matchingPullRequests\":{\"nodes\": [{\"activeLockReason\": \"OFF_TOPIC\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "," + "\"push\":{\"id\": \"x\"}" + "," + "\"repository\":{\"allowUpdateBranch\": true}" + ","
                    + "\"resourcePath\":\"x\"" + "," + "\"status\":\"COMPLETED\"" + ","
                    + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"url\":\"x\"" + ","
                    + "\"workflowRun\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "}";

    private static List<Object> readWithArguments(final GitHubCheckSuiteSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.app(GitHubAppSelector::clientId));
        values.add(selector.branch(GitHubRefSelector::id));
        values.add(selector.checkRuns(
                Paging.first(1),
                GitHubCheckSuiteCheckRunsFilterBuilder.builder()
                        .filterBy(GitHubCheckRunFilterBuilder.builder().build())
                        .build(),
                GitHubCheckRunSelector::completedAt));
        values.add(selector.commit(GitHubCommitSelector::abbreviatedOid));
        values.add(selector.conclusion());
        values.add(selector.createdAt());
        values.add(selector.creator(GitHubUserSelector::anyPinnableItems));
        values.add(selector.databaseId());
        values.add(selector.id());
        values.add(selector.matchingPullRequests(
                Paging.first(1),
                GitHubCheckSuiteMatchingPullRequestsFilterBuilder.builder()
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
        values.add(selector.push(GitHubPushSelector::id));
        values.add(selector.repository(GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.resourcePath());
        values.add(selector.status());
        values.add(selector.updatedAt());
        values.add(selector.url());
        values.add(selector.workflowRun(GitHubWorkflowRunSelector::createdAt));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubCheckSuiteSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.checkRuns(Paging.first(1), GitHubCheckRunSelector::completedAt));
        values.add(selector.matchingPullRequests(Paging.first(1), GitHubPullRequestSelector::activeLockReason));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubCheckSuiteSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubCheckSuiteSelectorImpl::new, GitHubCheckSuiteSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        GitHubCheckConclusionState.ACTION_REQUIRED,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        1,
                        "x",
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null),
                        "x",
                        true,
                        "x",
                        GitHubCheckStatusState.COMPLETED,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubCheckSuiteSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubCheckSuiteSelectorImpl::new, GitHubCheckSuiteSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null));
    }
}
