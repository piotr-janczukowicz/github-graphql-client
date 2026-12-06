package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateIssueInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitHubUpdateIssueInputBuilder builder = GitHubUpdateIssueInputBuilder.builder(
                        ModelCatalogFixtures.updateIssueInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateIssueInput input =
                GitHubUpdateIssueInputBuilder.builder().id("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateIssueInput input = GitHubUpdateIssueInputBuilder.builder()
                .agentAssignment(GitHubAgentAssignmentInputBuilder.builder().build())
                .assigneeIds(List.of("x"))
                .assignees(List.of(
                        GitHubAssigneeUpdateInputBuilder.builder().actorId("x").build()))
                .body("x")
                .clientMutationId("x")
                .id("x")
                .issueFieldUpdates(List.of(GitHubIssueFieldUpdateInputBuilder.builder()
                        .fieldName("x")
                        .operation(GitHubIssueFieldUpdateOperation.ADD)
                        .build()))
                .issueType(GitHubIssueTypeUpdateInputBuilder.builder().build())
                .issueTypeId("x")
                .labelIds(List.of("x"))
                .labels(List.of(
                        GitHubLabelUpdateInputBuilder.builder().labelId("x").build()))
                .milestoneId("x")
                .projectIds(List.of("x"))
                .state(GitHubIssueState.CLOSED)
                .stateInput(GitHubIssueStateUpdateInputBuilder.builder()
                        .value(GitHubIssueState.CLOSED)
                        .build())
                .statusId("x")
                .title("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("agentAssignment", Map.ofEntries()),
                        entry("assigneeIds", List.of("x")),
                        entry("assignees", List.of(Map.ofEntries(entry("actorId", "x")))),
                        entry("body", "x"),
                        entry("clientMutationId", "x"),
                        entry("id", "x"),
                        entry(
                                "issueFieldUpdates",
                                List.of(Map.ofEntries(entry("fieldName", "x"), entry("operation", "ADD")))),
                        entry("issueType", Map.ofEntries()),
                        entry("issueTypeId", "x"),
                        entry("labelIds", List.of("x")),
                        entry("labels", List.of(Map.ofEntries(entry("labelId", "x")))),
                        entry("milestoneId", "x"),
                        entry("projectIds", List.of("x")),
                        entry("state", "CLOSED"),
                        entry("stateInput", Map.ofEntries(entry("value", "CLOSED"))),
                        entry("statusId", "x"),
                        entry("title", "x"));
    }
}
