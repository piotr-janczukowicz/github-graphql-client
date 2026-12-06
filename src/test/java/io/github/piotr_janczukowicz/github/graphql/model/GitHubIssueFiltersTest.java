package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubIssueFiltersTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubIssueFilters input = GitHubIssueFiltersBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubIssueFilters input = GitHubIssueFiltersBuilder.builder()
                .assignee(OptionalNull.of("x"))
                .createdBy("x")
                .issueFieldValues(
                        List.of(GitHubIssueFieldValueFilterBuilder.builder().build()))
                .labels(List.of("x"))
                .mentioned("x")
                .milestone(OptionalNull.of("x"))
                .milestoneNumber(OptionalNull.of("x"))
                .since(Instant.parse("2024-05-01T10:15:30Z"))
                .states(List.of(GitHubIssueState.CLOSED))
                .type("x")
                .viewerSubscribed(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("assignee", "x"),
                        entry("createdBy", "x"),
                        entry("issueFieldValues", List.of(Map.ofEntries())),
                        entry("labels", List.of("x")),
                        entry("mentioned", "x"),
                        entry("milestone", "x"),
                        entry("milestoneNumber", "x"),
                        entry("since", "2024-05-01T10:15:30Z"),
                        entry("states", List.of("CLOSED")),
                        entry("type", "x"),
                        entry("viewerSubscribed", true));
    }

    @Test
    void toVariable_shouldSendNull_whenAssigneeIsExplicitlyNull() {
        final GitHubIssueFilters input = GitHubIssueFiltersBuilder.builder()
                .assignee(OptionalNull.ofNull())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsEntry("assignee", null);
    }

    @Test
    void toVariable_shouldSendNull_whenMilestoneIsExplicitlyNull() {
        final GitHubIssueFilters input = GitHubIssueFiltersBuilder.builder()
                .milestone(OptionalNull.ofNull())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsEntry("milestone", null);
    }

    @Test
    void toVariable_shouldSendNull_whenMilestoneNumberIsExplicitlyNull() {
        final GitHubIssueFilters input = GitHubIssueFiltersBuilder.builder()
                .milestoneNumber(OptionalNull.ofNull())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsEntry("milestoneNumber", null);
    }
}
