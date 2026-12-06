package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubIssueStateUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenValueIsNull() {
        final GitHubIssueStateUpdateInputBuilder builder = GitHubIssueStateUpdateInputBuilder.builder(
                        ModelCatalogFixtures.issueStateUpdateInput())
                .value(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubIssueStateUpdateInput input = GitHubIssueStateUpdateInputBuilder.builder()
                .value(GitHubIssueState.CLOSED)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("value", "CLOSED"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubIssueStateUpdateInput input = GitHubIssueStateUpdateInputBuilder.builder()
                .confidence(GitHubIssueEventConfidenceLevel.HIGH)
                .duplicateIssueId("x")
                .rationale("x")
                .stateReason(GitHubIssueClosedStateReason.COMPLETED)
                .suggest(true)
                .value(GitHubIssueState.CLOSED)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("confidence", "HIGH"),
                        entry("duplicateIssueId", "x"),
                        entry("rationale", "x"),
                        entry("stateReason", "COMPLETED"),
                        entry("suggest", true),
                        entry("value", "CLOSED"));
    }
}
