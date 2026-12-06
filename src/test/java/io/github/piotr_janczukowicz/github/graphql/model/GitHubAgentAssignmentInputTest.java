package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAgentAssignmentInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubAgentAssignmentInput input =
                GitHubAgentAssignmentInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubAgentAssignmentInput input = GitHubAgentAssignmentInputBuilder.builder()
                .baseRef("x")
                .customAgent("x")
                .customInstructions("x")
                .targetRepositoryId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("baseRef", "x"),
                        entry("customAgent", "x"),
                        entry("customInstructions", "x"),
                        entry("targetRepositoryId", "x"));
    }
}
