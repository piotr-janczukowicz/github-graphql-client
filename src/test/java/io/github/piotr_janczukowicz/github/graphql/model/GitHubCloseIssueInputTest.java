package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCloseIssueInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIssueIdIsNull() {
        final GitHubCloseIssueInputBuilder builder = GitHubCloseIssueInputBuilder.builder(
                        ModelCatalogFixtures.closeIssueInput())
                .issueId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("issueId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubCloseIssueInput input =
                GitHubCloseIssueInputBuilder.builder().issueId("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("issueId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubCloseIssueInput input = GitHubCloseIssueInputBuilder.builder()
                .clientMutationId("x")
                .confidence(GitHubIssueEventConfidenceLevel.HIGH)
                .duplicateIssueId("x")
                .isSuggestion(true)
                .issueId("x")
                .rationale("x")
                .stateReason(GitHubIssueClosedStateReason.COMPLETED)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("confidence", "HIGH"),
                        entry("duplicateIssueId", "x"),
                        entry("isSuggestion", true),
                        entry("issueId", "x"),
                        entry("rationale", "x"),
                        entry("stateReason", "COMPLETED"));
    }
}
