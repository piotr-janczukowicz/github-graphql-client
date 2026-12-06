package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPendingIssueSuggestionRefTest {

    @Test
    void constructor_shouldRefuseNull_whenKindIsNull() {
        final GitHubPendingIssueSuggestionRefBuilder builder = GitHubPendingIssueSuggestionRefBuilder.builder(
                        ModelCatalogFixtures.pendingIssueSuggestionRef())
                .kind(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("kind");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubPendingIssueSuggestionRef input = GitHubPendingIssueSuggestionRefBuilder.builder()
                .kind(GitHubPendingIssueSuggestionKind.ASSIGNEE)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("kind", "ASSIGNEE"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubPendingIssueSuggestionRef input = GitHubPendingIssueSuggestionRefBuilder.builder()
                .assigneeId("x")
                .issueFieldId("x")
                .issueTypeId("x")
                .kind(GitHubPendingIssueSuggestionKind.ASSIGNEE)
                .labelId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("assigneeId", "x"),
                        entry("issueFieldId", "x"),
                        entry("issueTypeId", "x"),
                        entry("kind", "ASSIGNEE"),
                        entry("labelId", "x"));
    }
}
