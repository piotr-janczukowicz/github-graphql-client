package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRemoveSubIssueInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIssueIdIsNull() {
        final GitHubRemoveSubIssueInputBuilder builder = GitHubRemoveSubIssueInputBuilder.builder(
                        ModelCatalogFixtures.removeSubIssueInput())
                .issueId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("issueId");
    }

    @Test
    void constructor_shouldRefuseNull_whenSubIssueIdIsNull() {
        final GitHubRemoveSubIssueInputBuilder builder = GitHubRemoveSubIssueInputBuilder.builder(
                        ModelCatalogFixtures.removeSubIssueInput())
                .subIssueId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("subIssueId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubRemoveSubIssueInput input = GitHubRemoveSubIssueInputBuilder.builder()
                .issueId("x")
                .subIssueId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("issueId", "x"), entry("subIssueId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubRemoveSubIssueInput input = GitHubRemoveSubIssueInputBuilder.builder()
                .clientMutationId("x")
                .issueId("x")
                .subIssueId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("issueId", "x"), entry("subIssueId", "x"));
    }
}
