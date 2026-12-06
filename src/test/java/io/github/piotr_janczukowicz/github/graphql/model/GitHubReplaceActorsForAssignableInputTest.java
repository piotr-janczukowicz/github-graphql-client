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
class GitHubReplaceActorsForAssignableInputTest {

    @Test
    void constructor_shouldRefuseNull_whenAssignableIdIsNull() {
        final GitHubReplaceActorsForAssignableInputBuilder builder =
                GitHubReplaceActorsForAssignableInputBuilder.builder(
                                ModelCatalogFixtures.replaceActorsForAssignableInput())
                        .assignableId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("assignableId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubReplaceActorsForAssignableInput input = GitHubReplaceActorsForAssignableInputBuilder.builder()
                .assignableId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("assignableId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubReplaceActorsForAssignableInput input = GitHubReplaceActorsForAssignableInputBuilder.builder()
                .actorIds(List.of("x"))
                .actorLogins(List.of("x"))
                .agentAssignment(GitHubAgentAssignmentInputBuilder.builder().build())
                .assignableId("x")
                .assignees(List.of(
                        GitHubAssigneeUpdateInputBuilder.builder().actorId("x").build()))
                .clientMutationId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("actorIds", List.of("x")),
                        entry("actorLogins", List.of("x")),
                        entry("agentAssignment", Map.ofEntries()),
                        entry("assignableId", "x"),
                        entry("assignees", List.of(Map.ofEntries(entry("actorId", "x")))),
                        entry("clientMutationId", "x"));
    }
}
