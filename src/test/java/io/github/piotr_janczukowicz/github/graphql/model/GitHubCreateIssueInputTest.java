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
class GitHubCreateIssueInputTest {

    @Test
    void constructor_shouldRefuseNull_whenRepositoryIdIsNull() {
        final GitHubCreateIssueInputBuilder builder = GitHubCreateIssueInputBuilder.builder(
                        ModelCatalogFixtures.createIssueInput())
                .repositoryId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repositoryId");
    }

    @Test
    void constructor_shouldRefuseNull_whenTitleIsNull() {
        final GitHubCreateIssueInputBuilder builder = GitHubCreateIssueInputBuilder.builder(
                        ModelCatalogFixtures.createIssueInput())
                .title(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("title");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubCreateIssueInput input = GitHubCreateIssueInputBuilder.builder()
                .repositoryId("x")
                .title("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("repositoryId", "x"), entry("title", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubCreateIssueInput input = GitHubCreateIssueInputBuilder.builder()
                .agentAssignment(GitHubAgentAssignmentInputBuilder.builder().build())
                .assigneeIds(List.of("x"))
                .body("x")
                .clientMutationId("x")
                .issueFields(List.of(GitHubIssueFieldCreateOrUpdateInputBuilder.builder()
                        .fieldId("x")
                        .build()))
                .issueTemplate("x")
                .issueTypeId("x")
                .labelIds(List.of("x"))
                .milestoneId("x")
                .parentIssueId("x")
                .projectIds(List.of("x"))
                .projectV2Ids(List.of("x"))
                .repositoryId("x")
                .statusId("x")
                .title("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("agentAssignment", Map.ofEntries()),
                        entry("assigneeIds", List.of("x")),
                        entry("body", "x"),
                        entry("clientMutationId", "x"),
                        entry("issueFields", List.of(Map.ofEntries(entry("fieldId", "x")))),
                        entry("issueTemplate", "x"),
                        entry("issueTypeId", "x"),
                        entry("labelIds", List.of("x")),
                        entry("milestoneId", "x"),
                        entry("parentIssueId", "x"),
                        entry("projectIds", List.of("x")),
                        entry("projectV2Ids", List.of("x")),
                        entry("repositoryId", "x"),
                        entry("statusId", "x"),
                        entry("title", "x"));
    }
}
